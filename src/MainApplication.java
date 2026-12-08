import service.IEmailMaskingService;
import service.impl.EmailMaskingServiceImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainApplication {

    public static void main(String[] args) {
        // Khởi tạo danh sách đầu vào (ArrayList<String>)
        ArrayList<String> inputList = new ArrayList<>(Arrays.asList(
                "Java",
                "JavaCore",
                "List",
                "ArrayList",
                "tran.the.dung@vsi-international.com",
                "dungtt@gmail.com",
                "d@ung@vsi-international.com",
                "VietSoftw@re@vsi-international.com",
                "@@@gmail.com"
        ));

        System.out.println("=== Danh sách ban đầu (" + inputList.size() + " phần tử) ===");
        for (String item : inputList) {
            System.out.println("  \"" + item + "\"");
        }
        
        IEmailMaskingService emailMaskingService = new EmailMaskingServiceImpl();
        List<String> maskedEmails = emailMaskingService.filterAndMaskEmails(inputList);

        System.out.println("\n=== Kết quả sau khi gọi Service (" + maskedEmails.size() + " phần tử) ===");
        for (String item : maskedEmails) {
            System.out.println("  \"" + item + "\"");
        }
    }
}
