package com.springboot.service;

import com.springboot.model.DiaryPage;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DiaryService {

    private final List<DiaryPage> pages = new ArrayList<>();

    public DiaryService() {
        initializeDiary();
    }

    private void initializeDiary() {

        // หน้า 1
        pages.add(new DiaryPage(
            "วันแรกที่เราพบกัน ✦",
            "<p>วันนั้นนะ มันคือพรมลิขิตหรืออะไรก็ไม่รู้อ่ะ ทำไมอะไรดนใจให้เค้าทำแบบนั้น ที่เรียกใครก็ไม่รู้มานั่งข้างๆ</p>" +
            "<p>แต่พอเห็นเธอครั้งแรกเค้าก็ชอบเธอเลยจริงๆนะ ไม่ได้แค่เล่นแบบที่เธอบอกเลย</p>",
            "images/nest01.png",
            "18 กันยายน 2565"
        ));

        // หน้า 2
        pages.add(new DiaryPage(
            "ความทรงจำแรก ❀",
            "<p>ถ้าพูดถึงความทรงจำแรก ก็คงจะเป็นเดทแรกป่ะ กินไอติมแล้วให้เธอจ่าย 5555</p>" +
            "<p>แต่เอาจริงๆก็นึกไม่ออกเลยอ่ะ เพราะเราไปไหนมาไหน ทำอะไรด้วยกันเยอะเกินไป</p>",
            "images/Nest03.PNG",
            "19 กันยายน 2565"
        ));

        // หน้า 3
        pages.add(new DiaryPage(
            "วันที่คบกันวันแรก ✧",
            "<p>วันนี้เป็นวันพิเศษ เป็นวันแรกที่เราคบกัน คืนวันที่ 31 ธันวาคม เราไปเคาท์ดาวน์ด้วยกัน</p>" +
            "<p>ระหว่างทางกลับเธอถามตลอดว่าจะไม่ขออะไรหน่อยหรอ จนสุดท้ายเค้าขอเธอเป็นแฟนผ่านป้ายไฟ เขินมากจริงๆ</p>" +
            "<p>เวลาผ่านไปเร็วมาก แต่ทุกวันนี้อยู่กับเธอคือความสุข</p>",
            "images/nest02.png",
            "1 มกราคม 2566"
        ));

        // หน้า 4
        pages.add(new DiaryPage(
            "ชีวิตหลังคบกัน ✿",
            "<p>หลังคบกันได้ 13 วัน ก็ถึงวันเกิดเค้า และเธอคือคนแรกที่ทำอะไรพิเศษให้ น้ำตาแตกเลย</p>" +
            "<p>ช่วงปีแรกๆ ถึงจะทะเลาะกันบ้าง มีทั้งเรื่องดีและไม่ดี แต่เราก็ผ่านมาได้ด้วยกัน</p>" +
            "<p style='text-align: center; margin-top: 15px; font-style: italic;'>\"เราสองคนจะอยู่ด้วยกันตลอดไป\"</p>",
            "images/nest04.JPG",
            "13 มกราคม 2566"
        ));

        // หน้า 5
        pages.add(new DiaryPage(
            "หนึ่งปีที่ผ่านมา ✦",
            "<p>หนึ่งปีที่ผ่านมา เราผ่านอะไรมาเยอะมาก มีปัญหาหลายเรื่อง และมันเปลี่ยนหลายอย่างในชีวิต</p>" +
            "<p>เราไปเที่ยวหลายที่ ใช้ชีวิตกันสุดมาก และเป็นปีที่เค้าเปลี่ยนไปเยอะจริงๆ</p>" +
            "<p>แต่ไม่ว่าอย่างไร ขอบคุณนะที่ผ่านปีแรกมาด้วยกัน</p>",
            "images/Nest05.JPG",
            "01 มกราคม 2567"
        ));

        // หน้า 6
        pages.add(new DiaryPage(
            "ของขวัญที่มีค่า ✧",
            "<p>ของขวัญที่พิเศษที่สุด สำหรับเค้า ไม่ใช่สิ่งของอะไรเลย</p>" +
            "<p style='text-align: center; margin-top: 15px;'>แค่มีเธออยู่ในชีวิตนี้ ก็พอแล้ว</p>",
            "images/Nest06.JPG",
            "01 มกราคม 2566"
        ));

        // หน้า 7
        pages.add(new DiaryPage(
            "ก้าวเข้าสู่ปีที่สอง ❀",
            "<p>ปีที่สองเป็นปีที่หนักหน่วงที่สุด เราเกือบจะไม่ได้อยู่ด้วยกัน เพราะมีหลายเรื่องเข้ามาพร้อมกัน</p>" +
            "<p>มันเป็นปีที่มีปัญหามากที่สุด และเกือบจะไปกันไม่รอดจริงๆ</p>" +
            "<p>แต่สุดท้าย เราก็ยังผ่านมันมาด้วยกัน</p>",
            "images/Nest07.png",
            "01 มกราคม 2568"
        ));

        // หน้า 8
        pages.add(new DiaryPage(
            "และวันนี้ กำลังก้าวสู่ปีที่สาม ✦",
            "<p>ขอบคุณนะ ที่อยู่ด้วยกันมาโดยไม่เคยทิ้งเค้าไปไหน</p>" +
            "<p>สุดท้ายนี้ เค้าอยากบอกว่าเค้ารักเธอมากจริงๆ คนเก่งของเค้า</p>" +
            "<p style='text-align: center; margin-top: 15px;'>เธอคือคนพิเศษที่สุดในชีวิตเค้า</p>" +
            "<p style='text-align: center; margin-top: 10px; font-size: 20px;'>รักเสมอ และตลอดไป</p>",
            "images/Nest08.JPG",
            "01 มกราคม 2569"
        ));
    }

    public DiaryPage getPage(int pageNumber) {
        if (pageNumber < 1 || pageNumber > pages.size()) {
            return new DiaryPage(
                "หน้าที่ไม่พบ",
                "<p>ไม่พบหน้าที่คุณต้องการ</p>",
                null,
                null
            );
        }
        return pages.get(pageNumber - 1);
    }

    public int totalPages() {
        return pages.size();
    }

    public List<DiaryPage> getAllPages() {
        return new ArrayList<>(pages);
    }

    public void addPage(DiaryPage page) {
        pages.add(page);
    }
}
