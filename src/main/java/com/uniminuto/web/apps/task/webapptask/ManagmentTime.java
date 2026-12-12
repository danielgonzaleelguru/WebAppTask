/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.web.apps.task.webapptask;

import java.util.Date;

/**
 *
 * @author User
 */
public class ManagmentTime {
    public int dateDifferent(Date date1, Date date2){
        long difTime = date2.getTime()-date1.getTime();
        int difday = (int) (difTime / (1000 * 60 * 60 * 24));
        return difday;
    }
    public int datePlus(Date date1, Date date2){
        long difTime = date2.getTime()+date1.getTime();
        int difday = (int) (difTime / (1000 * 60 * 60 * 24));
        return difday;
    }
}
