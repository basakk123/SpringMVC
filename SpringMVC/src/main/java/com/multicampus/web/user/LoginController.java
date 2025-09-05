package com.multicampus.web.user;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.multicampus.biz.user.UserDAO;
import com.multicampus.biz.user.UserVO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	
	// 로그인 화면으로 이동
	@RequestMapping("/loginView.do")
	public String loginView() {
		return "login.html";
	}
	
	// 로그인 처리
	@RequestMapping("/login.do")
	public String login(UserVO vo, UserDAO dao, HttpSession session) {
		UserVO user = dao.getUser(vo);
		if(user != null) {
			session.setAttribute("user", user);
			// 리턴되는 문자열 앞에 forward:이나 redirect:을 붙이면 ViewResolver가 동작하지 않는다.
			return "forward:getBoardList.do";
		} else return "login.html";	
	}
}
