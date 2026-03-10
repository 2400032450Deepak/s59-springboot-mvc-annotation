package com.klu.controller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.klu.model.Student;

@RestController
@RequestMapping("/main")
@ResponseBody
public class Student_controller {
	
	Map<Integer, Student> sdb = new HashMap<Integer, Student>();
//	BASIC END POINTS
   @GetMapping("/welcome")
   @ResponseBody
   public String welocme()
   {
	   return "My dear Student Welcome";
   }
   
   @GetMapping("/add")
   @ResponseBody
   public int add() {
	   return (10+30);
   }
//   http://localhost:8080/main/sub/50/25
   @GetMapping("/sub/{a}/{b}")
   @ResponseBody
   public String sub(@PathVariable int a, @PathVariable int b) {
	   return "Result:"+(a-b);
   }
   
//   api end points 
   @GetMapping("/api/uname")
   @ResponseBody
   public String username(@RequestParam String uname) {
	   return "Entered username is: "+ uname;
   }
   
   @GetMapping("/api/course")
   @ResponseBody
   public String courseDetails(@RequestParam String cname, @RequestParam int duration) 
   {
	   return "Course Name is: "+ cname+ "Duration to complete is: "+ duration;
   }
   
   
   
//   crud operations without db
   @PostMapping("/studentdata/add")
   @ResponseBody
   public Student addData(@RequestBody Student s) {
	   sdb.put(s.getSid(), s);
	   return s;
   }
   
   @GetMapping("/studentdata/get")
   @ResponseBody
   public Collection<Student> getData() {
  	 return sdb.values();
   }
   
   @GetMapping("/studentdata/getbyid/{sid}")
   @ResponseBody
   public Student getDatabyId(@PathVariable int sid) {
	   return sdb.get(sid);
   }
   
//   http://localhost:8080/main/studentdata/update/35
   @PutMapping("/studentdata/update/{sid}")
   @ResponseBody
   public Student update(@PathVariable int sid,@RequestBody Student s ) {
	   s.setSid(sid);
	   sdb.put(sid, s);
	   return s;
   }
   
   @PatchMapping("/studentdata/updatename/{sid}")
   @ResponseBody
   public String updateName(@PathVariable int sid, @RequestParam String sname) {
	   return "Updation was done for id is:"+ sid+" with updated name is: "+ sname;
   }
   
   @DeleteMapping("/studentdata/delete/{sid}")
   
   public String deleteData(@PathVariable int sid) {
	   sdb.remove(sid);
	   return "deleted id:"+ sid;
   }
}
