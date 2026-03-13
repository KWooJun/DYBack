package com.dongyoung.mes.util;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Log4j2
@RestController
@RequiredArgsConstructor
@RequestMapping("/cron")
public class CronController {

    // 스케줄링 작업 작성.
    // 해당 API 는 GCP에 GOOGLE SCHEDULING 에 등록해야함.
    // 참고 : gs-core



}
