package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import java.io.File;
import okhttp3.Response;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* compiled from: FileResponseConvert.java */
/* loaded from: classes9.dex */
public final class cw7 extends vvd<tt7> {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f3016a;
    public final s6i b;
    public final boolean c;

    public cw7(@NonNull tt7 tt7, s6i s6i) {
        this.c = true;
        this.f3016a = tt7;
        this.b = s6i;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        String header = response.header(HttpHeaders.CONTENT_TYPE);
        if (response.body() == null || TextUtils.isEmpty(header) || (this.c && !header.toLowerCase().contains("application/octet-stream"))) {
            return null;
        }
        BufferedSource source = new ryi(response.body(), this.b).source();
        tt7 tt7 = this.f3016a;
        if (tt7 != null) {
            tt7 tt72 = new tt7(tt7.f() + ".tmp");
            if (!tt72.n().e() || tt72.n().p()) {
                tt72.n().x();
            }
            if (tt72.e() && tt72.q()) {
                tt72.d();
            }
            File file = tt72.b;
            BufferedSink buffer = Okio.buffer(Okio.sink(file));
            try {
                buffer.writeAll(source);
                buffer.flush();
                Util.closeQuietly(buffer);
                if (tt7.e() && tt7.q()) {
                    tt7.d();
                }
                file.renameTo(tt7.b);
                return tt7;
            } catch (Throwable th) {
                Util.closeQuietly(buffer);
                throw th;
            }
        } else {
            throw new IllegalArgumentException("argument is null");
        }
    }

    public cw7(@NonNull tt7 tt7, s6i s6i, boolean z) {
        this.c = true;
        this.f3016a = tt7;
        this.b = s6i;
        this.c = z;
    }
}
