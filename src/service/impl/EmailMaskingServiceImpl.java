package service.impl;

import service.IEmailMaskingService;

import java.util.ArrayList;
import java.util.List;

public class EmailMaskingServiceImpl implements IEmailMaskingService {

    private static final String AT_SYMBOL = "@";
    private static final String MASK_SUFFIX = "@...";

    @Override
    public List<String> filterAndMaskEmails(List<String> items) {
        List<String> result = new ArrayList<>();
        if (items == null || items.isEmpty()) {
            return result;
        }

        for (String item : items) {
            if (item != null && item.contains(AT_SYMBOL)) {
                int lastAtIndex = item.lastIndexOf('@');
                String prefix = item.substring(0, lastAtIndex).replace(AT_SYMBOL, "");
                result.add(prefix + MASK_SUFFIX);
            }
        }
        return result;
    }
}
