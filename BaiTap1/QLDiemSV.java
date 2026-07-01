package BaiTap1;
import java.util.Arrays;
import java.util.Scanner;
public class QLDiemSV {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] danhSachDiem = null;
        int soLuongSV = 0;

        while (true) {
            // Hiển thị menu quản lý
            System.out.println("\n******************QUẢN LÝ ĐIỂM SV****************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon = scanner.nextInt();

            switch (luaChon) {
                case 1:
                    System.out.print("\nNhập số lượng sinh viên: ");
                    soLuongSV = scanner.nextInt();
                    danhSachDiem = new double[soLuongSV];

                    for (int i = 0; i < soLuongSV; i++) {
                        while (true) {
                            System.out.print("Nhập điểm cho sinh viên thứ " + (i + 1) + ": ");
                            double diem = scanner.nextDouble();
                            if (diem >= 0 && diem <= 10) {
                                danhSachDiem[i] = diem;
                                break;
                            }
                            System.out.println("Cảnh báo: Điểm phải nằm trong khoảng từ 0 đến 10. Vui lòng nhập lại!");
                        }
                    }
                    System.out.println("Đã nhập dữ liệu thành công!");
                    break;

                case 2:
                    System.out.println("\n--- DANH SÁCH ĐIỂM ---");
                    if (danhSachDiem == null || soLuongSV == 0) {
                        System.out.println("Chưa có dữ liệu sinh viên. Vui lòng chọn chức năng 1!");
                    } else {
                        for (int i = 0; i < soLuongSV; i++) {
                            System.out.printf("Sinh viên %d: %,.1f điểm\n", (i + 1), danhSachDiem[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- ĐIỂM TRUNG BÌNH ---");
                    if (danhSachDiem == null || soLuongSV == 0) {
                        System.out.println("Chưa có dữ liệu để tính toán.");
                    } else {
                        double tong = 0;
                        for (double diem : danhSachDiem) {
                            tong += diem;
                        }
                        double dtb = tong / soLuongSV;
                        System.out.printf("Điểm trung bình của lớp là: %,.2f\n", dtb);
                    }
                    break;

                case 4:
                    System.out.println("\n--- ĐIỂM CAO NHẤT & THẤP NHẤT ---");
                    if (danhSachDiem == null || soLuongSV == 0) {
                        System.out.println("Chưa có dữ liệu để tìm kiếm.");
                    } else {
                        double max = danhSachDiem[0];
                        double min = danhSachDiem[0];
                        for (double diem : danhSachDiem) {
                            if (diem > max) max = diem;
                            if (diem < min) min = diem;
                        }
                        System.out.printf("Điểm cao nhất: %,.1f\n", max);
                        System.out.printf("Điểm thấp nhất: %,.1f\n", min);
                    }
                    break;

                case 5:
                    System.out.println("\n--- THỐNG KÊ ĐẠT & TRƯỢT ---");
                    if (danhSachDiem == null || soLuongSV == 0) {
                        System.out.println("Chưa có dữ liệu sinh viên.");
                    } else {
                        int dat = 0;
                        int truot = 0;
                        for (double diem : danhSachDiem) {
                            if (diem >= 5) {
                                dat++;
                            } else {
                                truot++;
                            }
                        }
                        System.out.println("Số lượng sinh viên ĐẠT (>= 5): " + dat);
                        System.out.println("Số lượng sinh viên TRƯỢT (< 5): " + truot);
                    }
                    break;

                case 6:
                    System.out.println("\n--- SẮP XẾP ĐIỂM TĂNG DẦN ---");
                    if (danhSachDiem == null || soLuongSV == 0) {
                        System.out.println("Chưa có dữ liệu sinh viên để sắp xếp.");
                    } else {
                        // Sử dụng thư viện có sẵn để sắp xếp mảng tăng dần
                        Arrays.sort(danhSachDiem);
                        System.out.println("Đã sắp xếp xong! Danh sách điểm mới:");
                        for (double diem : danhSachDiem) {
                            System.out.printf("%,.1f  ", diem);
                        }
                        System.out.println();
                    }
                    break;

                case 7:
                    System.out.println("\n--- THỐNG KÊ GIỎI & XUẤT SẮC ---");
                    if (danhSachDiem == null || soLuongSV == 0) {
                        System.out.println("Chưa có dữ liệu sinh viên.");
                    } else {
                        int gioiXuatSac = 0;
                        for (double diem : danhSachDiem) {
                            if (diem >= 8) {
                                gioiXuatSac++;
                            }
                        }
                        System.out.println("Số lượng sinh viên đạt loại Giỏi và Xuất sắc (>= 8): " + gioiXuatSac);
                    }
                    break;

                case 8:
                    System.out.println("Đang thoát chương trình quản lý điểm. Tạm biệt!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 8!");
                    break;
            }
        }
    }
}
