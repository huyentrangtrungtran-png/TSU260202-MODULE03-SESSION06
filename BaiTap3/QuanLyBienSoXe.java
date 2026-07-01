package BaiTap3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class QuanLyBienSoXe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> danhSachBienSo = new ArrayList<>();

        while (true) {
            // Hiển thị menu quản lý
            System.out.println("\n******************QUẢN LÝ BIỂN SỐ XE****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ dòng trống sau khi nhập số

            switch (luaChon) {
                case 1:
                    System.out.println("\n--- THÊM BIỂN SỐ XE (Nhập 'STOP' để dừng) ---");
                    while (true) {
                        System.out.print("Nhập biển số xe (VD: 30F-123.45): ");
                        String bienSo = scanner.nextLine().trim().toUpperCase();

                        if (bienSo.equalsIgnoreCase("STOP")) {
                            break;
                        }

                        // Kiểm tra định dạng cơ bản (độ dài tối thiểu để lấy mã tỉnh)
                        if (bienSo.length() < 2) {
                            System.out.println("Biển số không hợp lệ. Vui lòng nhập lại!");
                            continue;
                        }

                        danhSachBienSo.add(bienSo);
                        System.out.println("Đã thêm thành công biển số: " + bienSo);
                    }
                    break;

                case 2:
                    System.out.println("\n--- DANH SÁCH BIỂN SỐ XE ---");
                    if (danhSachBienSo.isEmpty()) {
                        System.out.println("Danh sách trống. Vui lòng chọn chức năng 1 để thêm!");
                    } else {
                        for (int i = 0; i < danhSachBienSo.size(); i++) {
                            System.out.printf("%d. %s\n", (i + 1), danhSachBienSo.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- TÌM KIẾM CHÍNH XÁC BIỂN SỐ ---");
                    if (danhSachBienSo.isEmpty()) {
                        System.out.println("Chưa có dữ liệu biển số xe.");
                    } else {
                        System.out.print("Nhập biển số xe cần tìm chính xác: ");
                        String tuKhoa = scanner.nextLine().trim().toUpperCase();

                        boolean timThay = false;
                        for (String bienSo : danhSachBienSo) {
                            if (bienSo.equals(tuKhoa)) {
                                System.out.println("-> Tìm thấy biển số xe: " + bienSo);
                                timThay = true;
                                break; // Tìm thấy chính xác nên dừng vòng lặp
                            }
                        }
                        if (!timThay) {
                            System.out.println("Không tìm thấy biển số xe: " + tuKhoa);
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- TÌM BIỂN SỐ THEO MÃ TỈNH ---");
                    if (danhSachBienSo.isEmpty()) {
                        System.out.println("Chưa có dữ liệu biển số xe.");
                    } else {
                        System.out.print("Nhập mã tỉnh cần tìm (VD: 30, 29, 51): ");
                        String maTinh = scanner.nextLine().trim();

                        System.out.println("Các biển số thuộc mã tỉnh " + maTinh + ":");
                        boolean coBienSoTinh = false;
                        for (String bienSo : danhSachBienSo) {
                            // Kiểm tra xem biển số có bắt đầu bằng mã tỉnh vừa nhập không
                            if (bienSo.startsWith(maTinh)) {
                                System.out.println("- " + bienSo);
                                coBienSoTinh = true;
                            }
                        }
                        if (!coBienSoTinh) {
                            System.out.println("(Không tìm thấy biển số nào thuộc mã tỉnh này)");
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- SẮP XẾP BIỂN SỐ XE TĂNG DẦN ---");
                    if (danhSachBienSo.isEmpty()) {
                        System.out.println("Không có dữ liệu biển số để sắp xếp.");
                    } else {
                        // Sắp xếp tăng dần theo bảng chữ cái và chữ số
                        Collections.sort(danhSachBienSo);
                        System.out.println("Đã sắp xếp xong! Vui lòng chọn chức năng 2 để xem kết quả.");
                    }
                    break;

                case 6:
                    System.out.println("Đang thoát chương trình quản lý biển số xe. Tạm biệt!");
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
