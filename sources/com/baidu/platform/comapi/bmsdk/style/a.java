package com.baidu.platform.comapi.bmsdk.style;

/* compiled from: BmStyleUtils.java */
/* loaded from: classes.dex */
public class a {
    public static int a(int i) {
        return ((i & 255) << 16) | (((-16777216 & i) >> 24) << 24) | (((65280 & i) >> 8) << 8) | ((16711680 & i) >> 16);
    }
}
