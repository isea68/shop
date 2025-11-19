package com.kworld.shop.controller;

import java.io.File;
import java.util.List;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kworld.shop.service.IF_BoardService;
import com.kworld.shop.vo.BoardVO;
import com.kworld.shop.vo.PageVO;

import lombok.RequiredArgsConstructor;


@Controller
@RequiredArgsConstructor  // lombok 생성자
@RequestMapping("board")  // board로 묶는다.
public class BoardController {
	//private final IF_BoardService bsrv;
    private final MainController mainController;
	
	/* @Autowired
	BoardSevice boardservice; */
	
	//private final BoardService boardservice;
    private final IF_BoardService boardservice;
//    BoardController(MainController mainController) {
//        this.mainController = mainController;
//		this.boardservice = new BoardService();
//    }
	/* @Autowired
	public BoardController(BoardService boardservice) {
		this.boardservice=boardservice;
	} */
	private static final String UPLOAD_DIR = "C:/upload1/";

	@GetMapping("/file/download")
	public ResponseEntity<Resource> downloadFile(@RequestParam("savedName") String savedName) throws Exception {

		// 서버 저장 경로
		File file = new File(UPLOAD_DIR + savedName);
		if (!file.exists()) {
			return ResponseEntity.notFound().build();
		}

		// Resource 생성
		Resource resource = new FileSystemResource(file);

		// 다운로드용 ResponseEntity 반환
		return ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM).body(resource);
	}
	@GetMapping("/list")
	public String list(@RequestParam(name="page", defaultValue="1") int page, Model model) {
		//클라이언트가 보낸 파라미터는 기본이 문자임 : int는 미인식
		int size=10;
		int totalCount = boardservice.getTotalBoardCount();
		PageVO pageVO = new PageVO(page, size, totalCount);
		int offset = pageVO.getOffset();
		List<BoardVO> boards = boardservice.selectList(offset, size);
		
		model.addAttribute("boards", boards);
		model.addAttribute("pageVO", pageVO);
		return "board/list";		
		
		//System.out.println("aaa");
		//List<BoardVO> boards = boardservice.selectList();
//		for(BoardVO b:boards) {
//			System.out.println(b.toString());
//		}
		//model.addAttribute("boards", boards);  //모델은 뷰에게 값을 넘겨줌, 넘겨준 값의 타입은? 리터럴/객체/리스트
		//return "board/list";
	}
	@GetMapping("/wrform")
	public String wrform() {
		return "board/majorWrite";
	}
	@PostMapping("/insert")
	public String insert(@ModelAttribute BoardVO boardvo,
			@RequestParam(value="files", required=false) List<MultipartFile> files) {
		//System.out.println(boardvo.toString());
		//디버깅
		for(MultipartFile f : files) {
			System.out.println(f.getOriginalFilename());
		}
		
		boardservice.insert(boardvo, files);
		//TODO: process POST request
		return "redirect:/board/list";  // 다시 controller로 감
	}
	@PostMapping("/modprocess")
	public String modprocess(@ModelAttribute BoardVO boardvo) {
		boardservice.update(boardvo);
		//TODO: process POST request
		return "redirect:/board/list";  // 다시 controller로 감
	}
	@GetMapping("/del/{id}")  //pathVariable 방식
	public String getMethodName(@PathVariable("id") Integer id) {
		boardservice.delete(id);
		//id번의 글을 삭제한다는 의미 > 데이터베이스 작업
		return "redirect:/board/list";
	}
	@GetMapping("/detail/{id}")  //pathVariable 방식
	public String getDetail(@PathVariable("id") Integer id, Model model) {
		//boardservice.viewDetail(id);
		//책임은 mapping > 파라미터 받기 > 서비스요청(선택) > 뷰에게 값 넘김(선택)
		// > 리턴타입 정의 html or 데이터
		//boardservice.viewDetail(id);
		model.addAttribute("boardvo", boardservice.viewDetail(id));
		return "board/detail";
	}
	@GetMapping("/mod")  //client가 /mod?id=aaa 쿼리스트링 방식
	public String getMod(@RequestParam("id") Integer id, Model model) {
		//서비스에게 요청한 글을 받아서 저장한다
		BoardVO boardvo = boardservice.mod(id);
		//뷰에게 넘겨 줘야 해서 Model객체가 필요함
		model.addAttribute("boardvo", boardvo);
		return "/board/majorMod";
	}
	

}
