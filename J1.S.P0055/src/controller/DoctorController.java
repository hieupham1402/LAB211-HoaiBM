/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import model.Doctor;
import java.util.HashMap;
import java.util.Map;
import view.DoctorView;

/**
 *
 * @author win
 */
public class DoctorController {

    private Map<String, Doctor> doctorMap;
    private DoctorView view;

    public DoctorController() {
        doctorMap = new HashMap<>();
        view = new DoctorView();
        view.showMenuChoice();
    }

    public void setDoctorMap(Map<String, Doctor> doctorMap) {
        this.doctorMap = doctorMap;
    }

    public void run() {
        int choice;
        do {
            view.showMenu();
            choice = view.getChoice();
            switch (choice) {
                case 1:
                    addDoctor();
                    break;
                case 2:
                    updateDoctor();
                    break;
                case 3:
                    deleteDoctor();
                    break;
                case 4:
                    searchDoctor();
                    break;
                case 5:
                    displayAllDoctors();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
            }
        } while (choice != 6);
    }

    //Thêm mới doctor - trùng doctor code -> báo lỗi
    public void addDoctor() {
        String code = view.getCode();
        String name = view.getName();
        String specialization = view.getSpecialization();
        int availability = view.getAvailability();
        //khởi tạo đối tượng doctor có các trường thông tin dùng để lưu trữ khi thêm mới
        Doctor doctor = new Doctor(code, name, specialization, availability);
        //kiểm tra trùng lặp và khi dùng containsKey sẽ kiểm tra Doctor Code đã tồn tại trong Map hay chưa
        //doctor.getCode() đc lấy từ model nếu kiểm tra containsKey mà ok thì sẽ lấy đc doctor code và chạy xuống else nếu trùng thì chạy vào if
        // doctor.getCode() lấy Doctor Code từ đối tượng Doctor vừa khởi tạo
        if (doctorMap.containsKey(doctor.getCode())) {
            //Nếu Doctor Code đã tồn tại thì hiển thị lỗi
            view.setError("Doctor code [" + doctor.getCode() + "] is duplicate.");
            view.displayErrorMessages();
        } else {
            /**
             * Thêm Doctor mới vào hệ thống bằng put() doctor.getCode() là key
             * (Doctor Code) doctor là value (đối tượng Doctor) Do đã kiểm tra
             * trùng ở trên nên chỉ khi không trùng mới chạy đến đây
             */
            doctorMap.put(doctor.getCode(), doctor);
            view.setMess("Doctor added successfully: " + doctor);
            view.displayMessages();
        }
    }

    /**
     * Update thông tin Doctor dựa theo Doctor Code
     */
    public void updateDoctor() {

        // Nhập Doctor Code để tìm Doctor cần cập nhật trong doctorMap
        // Nếu không tồn tại thì hiển thị lỗi
        String code = view.getCode();

        /**
         * containsKey(code) dùng để kiểm tra Doctor Code (key) có tồn tại trong
         * hệ thống hay không Nếu không tồn tại thì báo lỗi và dừng hàm bằng
         * return
         */
        if (!doctorMap.containsKey(code)) {
            view.setError("Doctor code doesn’t exist.");
            view.displayErrorMessages();
            return;
        }

        /**
         * Nếu Doctor Code tồn tại thì hiển thị thông tin Doctor trước khi cập
         * nhật
         */
        view.setMess("Before update: " + doctorMap.get(code));
        view.displayMessages();

        // Nhập thông tin mới (không nhập lại Doctor Code)
        view.setMess("ENTER NEW INFO:");
        view.displayMessages();
        String name = view.getName();
        String specialization = view.getSpecialization();
        int availability = view.getAvailability();

        // Khởi tạo biến newDoctor chứa thông tin Doctor sau khi cập nhật
        // Doctor Code giữ nguyên vì là key
        Doctor newDoctor = new Doctor(code, name, specialization, availability);

        /**
         * put(code, newDoctor) dùng để cập nhật Doctor trong hệ thống code là
         * key không thay đổi newDoctor là value mới sẽ ghi đè value cũ put lúc
         * này không thêm mới mà chỉ ghi đè dữ liệu
         */
        doctorMap.put(code, newDoctor);

        // Hiển thị thông báo cập nhật thành công
        view.setMess("Doctor updated successfully: " + doctorMap.get(code));
        view.displayMessages();
    }

    public void deleteDoctor() {
        String code = view.getCode();
        if (!doctorMap.containsKey(code)) {
            view.setError("Doctor code doesn’t exist.");
            view.displayErrorMessages();
            return;
        }
        if (doctorMap.remove(code) != null) {
            view.setMess("Doctor deleted successfully!");
            view.displayMessages();
        } else {
            view.setError("Delete false");
            view.displayErrorMessages();
        }
    }

    public void searchDoctor() {
        String input = view.getKeySearch();
        Map<String, Doctor> result = new HashMap<>();
        for (Doctor doctor : doctorMap.values()) {
            if (doctor.getCode().toLowerCase().contains(input.toLowerCase())
                    || doctor.getName().toLowerCase().contains(input.toLowerCase())
                    || doctor.getSpecialization().toLowerCase().contains(input.toLowerCase())) {
                result.put(doctor.getCode(), doctor);
            }
        }
        if (result.isEmpty()) {
            view.setError("No matching doctors found.");
            view.displayErrorMessages();
        } else {
            DoctorController manager = new DoctorController();
            manager.setDoctorMap(result);
            manager.displayAllDoctors();
        }
    }

    public void displayAllDoctors() {
        if (doctorMap.isEmpty()) {
            view.setError("List is empty!");
            view.displayErrorMessages();
            return;
        }
        String strHeader = String.format("%-10s %-20s %-20s %-10s", "Code", "Name",
                "Specialization", "Availability");
        view.setHeader(strHeader);
        StringBuilder body = new StringBuilder();
        for (Doctor doctor : doctorMap.values()) {
            body.append(String.format("%-10s %-20s %-20s %-10s\n", doctor.getCode(), doctor.getName(),
                    doctor.getSpecialization(), doctor.getAvailability()));
        }
        view.setBody(body.toString());
        view.displayDoctors();
    }
}
