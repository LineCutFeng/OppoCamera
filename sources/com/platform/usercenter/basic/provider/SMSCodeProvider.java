package com.platform.usercenter.basic.provider;

import android.telephony.SmsMessage;
import android.text.TextUtils;

/* loaded from: classes4.dex */
public class SMSCodeProvider {
    public static String getSMSCode(SmsMessage smsMessage, int i) {
        try {
            return paramSMS(smsMessage, i);
        } catch (Exception unused) {
            return "";
        }
    }

    private static String paramSMS(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("[^0-9]");
        for (String str2 : split) {
            if (!TextUtils.isEmpty(str2) && TextUtils.isDigitsOnly(str2) && i == str2.trim().length()) {
                return str2;
            }
        }
        return null;
    }

    public static String getSMSCode(String str, int i) {
        try {
            return paramSMS(str, i);
        } catch (Exception unused) {
            return "";
        }
    }

    private static String paramSMS(SmsMessage smsMessage, int i) {
        return smsMessage == null ? "" : paramSMS(smsMessage.getDisplayMessageBody(), i);
    }
}
