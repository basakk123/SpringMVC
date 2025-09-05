package com.multicampus.web.board;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

import com.multicampus.biz.board.BoardDAO;
import com.multicampus.biz.board.BoardVO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class GetBoardController implements Controller {

	@Override
	public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) {
		System.out.println("글 상세 조회 기능 처리");
		
		// 1. 사용자 입력정보 추출
		String seq = request.getParameter("seq");	
		
		// 2. DB 연동 처리
		BoardVO vo = new BoardVO();
		vo.setSeq(Integer.parseInt(seq));
		
		BoardDAO dao = new BoardDAO();
		BoardVO board = dao.getBoard(vo);
		
		// 3. 검색 결과를 request에 저장하고 JSP 화면으로 이동한다.
		request.setAttribute("board", board);
		
		// 4 . 화면 이동
		ModelAndView mav = new ModelAndView();
		mav.setViewName("getBoard.jsp");
		return mav;
	}

}
