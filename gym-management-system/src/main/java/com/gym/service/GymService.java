package com.gym.service;

import com.gym.dao.*;
import com.gym.model.*;

public class GymService {

    MemberDAO memberDAO = new MemberDAO();
    TrainerDAO trainerDAO = new TrainerDAO();
    PaymentDAO paymentDAO = new PaymentDAO();
    AttendanceDAO attendanceDAO = new AttendanceDAO();

    public void registerMember(Member m) {
        memberDAO.addMember(m);
    }

    public void addTrainer(Trainer t) {
        trainerDAO.addTrainer(t);
    }

    public void recordPayment(Payment p) {
        paymentDAO.addPayment(p);
    }

    public void markAttendance(Attendance a) {
        attendanceDAO.markAttendance(a);
    }
}