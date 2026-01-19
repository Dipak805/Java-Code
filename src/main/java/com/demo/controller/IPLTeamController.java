package com.demo.controller;

import com.demo.model.IPLTeam;
import com.demo.service.IPLTeamService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/ipl")
public class IPLTeamController {

	 @Autowired
	    IPLTeamService service;

    // POST
    @PostMapping("/add")
    public String add(@RequestBody IPLTeam t) {
        return service.addTeam(t);
    }

    // GET
    @GetMapping("/all")
    public ArrayList<IPLTeam> all() {
        return service.getTeams();
    }

    // PUT
    @PutMapping("/update")
    public String update(@RequestBody IPLTeam t) {
        return service.update(t);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return service.delete(id);
    }
}
