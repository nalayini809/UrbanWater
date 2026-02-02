package com.water.app;

import java.util.Scanner;

import com.water.bean.Incident;
import com.water.bean.Technician;
import com.water.service.WaterService;

public class WaterMain {
	 private static WaterService service;
	 public static void main(String[] args){
	 service = new WaterService();
	 Scanner sc = new Scanner(System.in);
	 try {
	 Technician t = new Technician();
	 t.setTechnicianID("TECH2017");
	 t.setFullName("Arjun Nair");
	 t.setSpecialization("PIPELINE");
	 t.setAvailability("AVAILABLE");
	 t.setActiveAssignments(0);
	 boolean r = service.addNewTechnician(t);
	 System.out.println(r?"TECHNICIAN ADDED":"FAILED TO ADD TECHNICIAN");
	 } catch(Exception e){ System.out.println(e); }
	 try {
	 Incident inc = new Incident();
	 inc.setIncidentID(900035);
	 inc.setReporterName("Dev Patel");
	 inc.setZone("Zone-D");
	 inc.setSeverity("MEDIUM");
	 inc.setDescription("Leak near market area");
	 boolean r = service.reportIncident(inc);
	 System.out.println(r?"INCIDENT REPORTED":"FAILED TO REPORT INCIDENT");
	 } catch(Exception e){ System.out.println(e); }
	 sc.close();
	 }
	}