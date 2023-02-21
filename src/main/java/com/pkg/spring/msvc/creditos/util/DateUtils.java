package com.pkg.spring.msvc.creditos.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

@Component
public class DateUtils {
    @Value("jwt.time-zone")
    private String timeZone;

    public SimpleDateFormat simpleDateFormat(String pattern){
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        formatter.setTimeZone(TimeZone.getTimeZone(timeZone));
        return formatter;
    }

    public String getDateString(){
        Date now = new Date();
        return simpleDateFormat(Constants.FormatDate.DATE_SHORT).format(now);
    }

    public long getDateMillis() throws ParseException {
        Date now = new Date();
        String strDate= simpleDateFormat(Constants.FormatDate.DATE_SHORT).format(now);
        Date strNow=simpleDateFormat(Constants.FormatDate.DATE_SHORT).parse(strDate);

        return strNow.getTime();
    }

    public  Date getDateAddMonth(String fecha, int numeroMes) throws ParseException {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(simpleDateFormat(Constants.FormatDate.DATE_SHORT).parse(fecha));
        calendar.add(Calendar.MONTH, numeroMes);
        return calendar.getTime();
    }

    public String getNextDate(String date, int dia) throws ParseException {
        Date fecha = getDateAddMonth(date,Constants.App.N_MONTH);
        String format = simpleDateFormat(Constants.FormatDate.DATE_YYYY_MM).format(fecha)+"-"+dia;
        var parse = simpleDateFormat(Constants.FormatDate.DATE_SHORT).parse(format);
        return simpleDateFormat(Constants.FormatDate.DATE_SHORT).format(parse);
    }
}
