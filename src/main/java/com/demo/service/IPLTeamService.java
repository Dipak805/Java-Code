package com.demo.service;

import com.demo.dao.IPLTeamDao;
import com.demo.model.IPLTeam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class IPLTeamService {

    @Autowired
    IPLTeamDao dao;

    public String addTeam(IPLTeam t) {
        return dao.saveTeam(t);
    }

    public ArrayList<IPLTeam> getTeams() {
        return dao.getAll();
    }

    public String update(IPLTeam t) {
        return dao.updateTeam(t);
    }

    public String delete(int id) {
        return dao.deleteTeam(id);
    }
}
