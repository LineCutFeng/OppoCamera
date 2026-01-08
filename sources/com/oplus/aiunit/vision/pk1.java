package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.io.File;

/* compiled from: BaseAIBRData.kt */
/* loaded from: classes9.dex */
public abstract class pk1 {
    @Expose(serialize = false)

    /* renamed from: a  reason: collision with root package name */
    public String f8536a;
    @SerializedName("lastModifyTime")
    private Long b;
    @SerializedName("fileLength")
    private Long c;

    public abstract ContentValues a();

    public final Long b() {
        return this.c;
    }

    public final boolean c(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        this.f8536a = str;
        long j = (long) 1000;
        this.b = Long.valueOf((file.lastModified() / j) * j);
        this.c = Long.valueOf(file.length());
        return true;
    }

    public final String toString() {
        return "AIData(modifyTime=" + this.b + ", length=" + this.c + FileHighlighter.PARAMS_DIVIDER + hma.l(this.f8536a) + ')';
    }
}
