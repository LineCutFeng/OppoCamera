package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.tbl.exoplayer2.offline.DownloadHelper;
import com.oplus.tbl.exoplayer2.trackselection.TrackSelector;
import com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Set;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class df1 implements Function, bkl, TrackSelector.InvalidationListener, CloudLoggingInterceptor.a, IOTriFunction {
    public static void a(Exception exc, StringBuilder sb, String str) {
        sb.append(exc.getMessage());
        Log.e(str, sb.toString());
    }

    @Override // androidx.arch.core.util.Function
    public Object apply(Object obj) {
        return Boolean.valueOf(((SupportSQLiteDatabase) obj).inTransaction());
    }

    @Override // com.oplus.aiunit.vision.bkl
    public Object get() {
        return "not support content provider";
    }

    @Override // com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor.a
    public void log(String str) {
        jn3.c("Net", str);
    }

    @Override // com.oplus.tbl.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        DownloadHelper.b();
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        return Files.newByteChannel((Path) obj, (Set) obj2, (FileAttribute[]) obj3);
    }
}
