package service;

import java.util.List;

/**
 * Interface định nghĩa các nghiệp vụ xử lý danh sách chuỗi / email.
 */
public interface IEmailMaskingService {

    /**
     * Lọc các phần tử có chứa ký tự '@', xóa các ký tự '@' thừa phía trước
     * (chỉ giữ lại 1 ký tự '@' cuối cùng) và thay thế phần sau '@' bằng "...".
     *
     * @param items Danh sách chuỗi đầu vào
     * @return Danh sách các chuỗi đã được lọc và định dạng
     */
    List<String> filterAndMaskEmails(List<String> items);
}
