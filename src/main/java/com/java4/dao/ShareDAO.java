package com.java4.dao;

import com.java4.entity.Report;
import com.java4.entity.Share;
import java.util.List;

public interface ShareDAO {
    // Các hàm CRUD cơ bản có thể thêm ở đây nếu cần
    List<Report> getShareReport();
}