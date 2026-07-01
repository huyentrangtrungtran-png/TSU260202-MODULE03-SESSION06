

import java.util.Scanner;
import java.util.regex.Pattern;

public class QuanLyNguoiDung {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Biến lưu trữ thông tin người dùng
        String hoTen = "";
        String email = "";
        String soDienThoai = "";
        String matKhau = "";
        boolean daNhapThongTin = false;

        while (true) {
            // Hiển thị menu quản lý
            System.out.println("\n******************QUẢN LÝ NGƯỜI DÙNG****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ dòng trống sau khi nhập số

            switch (luaChon) {
                case 1:
                    System.out.println("\n--- NHẬP THÔNG TIN NGƯỜI DÙNG ---");
                    System.out.print("Nhập họ và tên: ");
                    hoTen = scanner.nextLine();
                    System.out.print("Nhập email: ");
                    email = scanner.nextLine();
                    System.out.print("Nhập số điện thoại: ");
                    soDienThoai = scanner.nextLine();
                    System.out.print("Nhập mật khẩu: ");
                    matKhau = scanner.nextLine();

                    daNhapThongTin = true;
                    System.out.println("Đã nhận thông tin sơ bộ! Vui lòng thực hiện các bước kiểm tra tiếp theo.");
                    break;

                case 2:
                    System.out.println("\n--- CHUẨN HÓA HỌ TÊN ---");
                    if (!daNhapThongTin) {
                        System.out.println("Vui lòng chọn chức năng 1 để nhập thông tin trước!");
                    } else {
                        // Loại bỏ khoảng trắng ở đầu/cuối và thay thế chuỗi nhiều khoảng trắng ở giữa bằng 1 khoảng trắng
                        String hoTenChuan = hoTen.trim().replaceAll("\\s+", " ");

                        // Viết hoa chữ cái đầu của mỗi từ
                        String[] cacTu = hoTenChuan.split(" ");
                        StringBuilder sb = new StringBuilder();
                        for (String tu : cacTu) {
                            if (!tu.isEmpty()) {
                                sb.append(Character.toUpperCase(tu.charAt(0)))
                                        .append(tu.substring(1).toLowerCase())
                                        .append(" ");
                            }
                        }
                        hoTen = sb.toString().trim();
                        System.out.println("Họ tên sau khi chuẩn hóa: " + hoTen);
                    }
                    break;

                case 3:
                    System.out.println("\n--- KIỂM TRA EMAIL ---");
                    if (!daNhapThongTin) {
                        System.out.println("Vui lòng chọn chức năng 1 để nhập thông tin trước!");
                    } else {
                        // Định dạng email tiêu chuẩn
                        String regexEmail = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
                        if (Pattern.matches(regexEmail, email)) {
                            System.out.println("Email '" + email + "' hợp lệ.");
                        } else {
                            System.out.println("Email không hợp lệ.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- KIỂM TRA SỐ ĐIỆN THOẠI ---");
                    if (!daNhapThongTin) {
                        System.out.println("Vui lòng chọn chức năng 1 để nhập thông tin trước!");
                    } else {
                        // Định dạng ĐTDĐ Việt Nam: Bắt đầu bằng 0, theo sau là 3, 5, 7, 8, 9 và có 9 chữ số phía sau (tổng 10 số)
                        String regexSdt = "^0[35789]\\d{8}$";
                        if (Pattern.matches(regexSdt, soDienThoai)) {
                            System.out.println("Số điện thoại '" + soDienThoai + "' hợp lệ.");
                        } else {
                            System.out.println("Số điện thoại không hợp lệ.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- KIỂM TRA MẬT KHẨU ---");
                    if (!daNhapThongTin) {
                        System.out.println("Vui lòng chọn chức năng 1 để nhập thông tin trước!");
                    } else {
                        // Tối thiểu 8 ký tự, ít nhất 1 chữ hoa, 1 chữ thường, 1 số, 1 ký tự đặc biệt
                        String regexMatKhau = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
                        if (Pattern.matches(regexMatKhau, matKhau)) {
                            System.out.println("Mật khẩu hợp lệ.");
                        } else {
                            System.out.println("Mật khẩu không hợp lệ.");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Đang thoát chương trình quản lý người dùng. Tạm biệt!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 6!");
                    break;
            }
        }
    }
}


