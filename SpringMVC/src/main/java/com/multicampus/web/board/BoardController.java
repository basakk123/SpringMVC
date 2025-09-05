package com.multicampus.web.board;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.multicampus.biz.board.BoardDAO;
import com.multicampus.biz.board.BoardVO;

@Controller
public class BoardController {

	// 글 등록 화면으로 이동
	@RequestMapping("/insertBoardView.do")
	public String insertBoardView() {
		return "/WEB-INF/insertBoard.html";
	}
	
	// 글 등록
	@RequestMapping("/insertBoard.do")
	public String insertBoard(BoardVO vo, BoardDAO dao) {
		dao.insertBoard(vo);
		return "getBoardList.do";
	}
	
	// 글 수정
	@RequestMapping("/updateBoard.do")
	public String updateBoard(BoardVO vo, BoardDAO dao) {
		dao.updateBoard(vo);
		return "getBoardList.do";
	}
	
	// 글 삭제
	@RequestMapping("/deleteBoard.do")
	public String deleteBoard(BoardVO vo, BoardDAO dao) {
		dao.deleteBoard(vo);
		return "getBoardList.do";
	}
	
	// 글 상세
	@RequestMapping("/getBoard.do")
	public String getBoard(BoardVO vo, BoardDAO dao, Model model) {
		// Model에 검색 결과를 저장하면 리터되는 JSP에서 검색 결과를 사용할 수 있다.
		model.addAttribute("board", dao.getBoard(vo)); // Model 정보			
		return "/WEB-INF/getBoard.jsp"; // View 이름 리턴
	}
	
	// 글 목록
	@RequestMapping("/getBoardList.do")
	public String getBoardList(BoardVO vo, BoardDAO dao, Model model) {
		// Null Check
		if(vo.getCondition() == null) vo.setCondition("title");
		if(vo.getKeyword() == null) vo.setKeyword("");
		// 검색 결과를 Model에 저장하면 JSP에서 사용할 수 있다. 
		model.addAttribute("boardList", dao.getBoardList(vo)); // Model 정보			
		return "/WEB-INF/getBoardList.jsp"; // View 이름 리턴
	}

}





