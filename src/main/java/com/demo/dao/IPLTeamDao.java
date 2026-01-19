package com.demo.dao;

import com.demo.model.IPLTeam;
import com.demo.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;

import org.springframework.stereotype.Repository;
@Repository
public class IPLTeamDao {

    ArrayList<IPLTeam> list = new ArrayList<>();

    // INSERT
    public String saveTeam(IPLTeam team) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
              "insert into iplteam(name,captain,trophies) values(?,?,?)"
            );

            ps.setString(1, team.getName());
            ps.setString(2, team.getCaptain());
            ps.setInt(3, team.getTrophies());

            ps.executeUpdate();

            // arraylist madhe sudha add
            list.add(team);

            return "Inserted Successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error";
        }
    }

    // SELECT ALL
    public ArrayList<IPLTeam> getAll() {

        list.clear();

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from iplteam");

            while (rs.next()) {

                IPLTeam t = new IPLTeam(
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getInt(4)
                );

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // UPDATE
    public String updateTeam(IPLTeam team) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
              "update iplteam set name=?, captain=?, trophies=? where id=?"
            );

            ps.setString(1, team.getName());
            ps.setString(2, team.getCaptain());
            ps.setInt(3, team.getTrophies());
            ps.setInt(4, team.getId());

            ps.executeUpdate();

            return "Updated";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error";
        }
    }

    // DELETE
    public String deleteTeam(int id) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
              con.prepareStatement("delete from iplteam where id=?");

            ps.setInt(1, id);

            ps.executeUpdate();

            return "Deleted";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error";
        }
    }
}
