package com.platform.usercenter.tools.algorithm;

import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public class Test {
    public static void main(String[] strArr) {
        XORUtils xORUtils = new XORUtils();
        System.out.println("xor:".concat(new String(xORUtils.decrypt("zd6RGVm28xPrhnfDKcQ9VrMBmMiaWFa2oSM= ".getBytes()), Charset.forName("GBK"))));
        String str = new String(xORUtils.encrypt("汉子".getBytes()));
        System.out.println("en0:".concat(str));
        System.out.println("en:".concat(new String(xORUtils.decrypt(str.getBytes()))));
        new String(xORUtils.encrypt("汉子".getBytes()));
        System.out.println("result:".concat(new String(xORUtils.decrypt("zd6RGVm28xPrhnfDKcQ9VrMBmMiaWFa2oSM= ".getBytes()))));
    }
}
