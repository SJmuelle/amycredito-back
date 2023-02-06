package com.pkg.spring.msvc.creditos.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

@Component
public class DateUtils {
    @Value("jwt.time-zone")
    private String timeZone;

    private SimpleDateFormat simpleDateFormat(){
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        formatter.setTimeZone(TimeZone.getTimeZone(timeZone));
        return formatter;
    }

    public String getDateString(){
        Date now = new Date();
        return simpleDateFormat().format(now);
    }

    public long getDateMillis() throws ParseException {
        Date now = new Date();
        String strDate= simpleDateFormat().format(now);
        Date strNow=simpleDateFormat().parse(strDate);

        return strNow.getTime();
    }
}
