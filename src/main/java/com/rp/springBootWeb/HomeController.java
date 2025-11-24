package com.rp.springBootWeb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.rp.springBootWeb.entity.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	@RequestMapping("/")
	public String Home() {
		System.out.println("Home Method");
		return "AddUser";
	}

	// Here data is fetching using the HttpServletRequest , means the value will be
	// present in the url.

//	@RequestMapping("add")
//	public String add(HttpServletRequest request,HttpSession session) {
//		System.out.println("Result page");
//		int num1=Integer.parseInt(request.getParameter("num1"));
//		int num2=Integer.parseInt(request.getParameter("num2"));
//		System.out.println("num1:"+num1);
//		System.out.println("num2:"+num2);
//		int result=num1+num2;
//		session.setAttribute("result",result);
//		return "Result.jsp";
//	}

	// Here RequestParam which is used to fetch the data from the form , like if we
	// are using the same variable present in the form inside the method no need of
	// RequestParam.
//	@RequestMapping("add")
//	public String add(@RequestParam("num1") int num, @RequestParam("num2") int num3, HttpSession session) {
//		System.out.println("Result page");
//		int result = num + num3;
//		session.setAttribute("result", result);
//		return "Result.jsp";
//	}

	// if we are giving .prefix and .suffix in the application.properties no need to
	// give .jsp in the controller page.
//	@RequestMapping("add")
//	public String add(@RequestParam("num1") int num, @RequestParam("num2") int num3, Model model) {
//		System.out.println("Result page");
//		int result = num + num3;
//		model.addAttribute("result", result);
//		return "Result";
//	}

	@RequestMapping("add")
	public ModelAndView add(@RequestParam("num1") int num, @RequestParam("num2") int num3, ModelAndView modelAndView) {
		System.out.println("Result page");
		int result = num + num3;
		modelAndView.addObject("result", result);
		modelAndView.setViewName("Result");
		return modelAndView;
	}

//	@RequestMapping("addUser")
//	public ModelAndView addUser(@RequestParam("id") int id, @RequestParam("name") String name,
//			@RequestParam("email") String email,ModelAndView modelAndView) {
//		User user=new User();
//		user.setId(id);
//		user.setName(name);
//		user.setEmail(email);
//		modelAndView.addObject("user",user);
//		modelAndView.setViewName("Result");
//		return modelAndView;
//	}
	
	@RequestMapping("addUser")
	public String addUser(@ModelAttribute User user1) {
		return "Result";
	}
	
}
