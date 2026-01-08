package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaExtractorDelegate.kt */
/* loaded from: classes8.dex */
public final class wkc {

    /* renamed from: a  reason: collision with root package name */
    public final MediaExtractor f11729a = new MediaExtractor();
    public ParcelFileDescriptor b;

    public final boolean a() {
        if (this.f11729a.getSampleSize() <= 0) {
            return true;
        }
        return false;
    }

    public final void b() {
        ParcelFileDescriptor parcelFileDescriptor = this.b;
        if (parcelFileDescriptor != null) {
            parcelFileDescriptor.close();
        }
        this.b = null;
        this.f11729a.release();
    }

    public final void c(Context context, Uri uri, qyc qyc) {
        Long l;
        long j;
        Long l2;
        long j2;
        int hashCode;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        if (xxd.a(context, uri)) {
            Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
            Object a2 = qyc.a("livephoto-micro-video-offset");
            if (a2 instanceof Long) {
                l = (Long) a2;
            } else {
                l = null;
            }
            if (l != null) {
                j = l.longValue();
            } else {
                j = 0;
            }
            Object a3 = qyc.a("livephoto-micro-video-length");
            if (a3 instanceof Long) {
                l2 = (Long) a3;
            } else {
                l2 = null;
            }
            if (l2 != null) {
                j2 = l2.longValue();
            } else {
                j2 = 0;
            }
            if (j < 0 || j2 <= 0) {
                StringBuilder a4 = gq.a("Invalid micro video offset(", j, ") or length(");
                a4.append(j2);
                throw new IllegalArgumentException(a4.toString());
            }
            String scheme = uri.getScheme();
            if (scheme == null || ((hashCode = scheme.hashCode()) == 3143036 ? !scheme.equals(BusinessConstants.AI_RECALL_RESOURCE_FILE) : hashCode != 951530617 || !scheme.equals("content"))) {
                throw new IllegalArgumentException("Asset from " + uri.getScheme() + ":// isn't support, uri is '" + uri + "'");
            }
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (openFileDescriptor != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    this.f11729a.setDataSource(openFileDescriptor.getFileDescriptor(), j, j2);
                    ParcelFileDescriptor parcelFileDescriptor = this.b;
                    if (parcelFileDescriptor != null) {
                        parcelFileDescriptor.close();
                    }
                    this.b = openFileDescriptor;
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r14 = Result.m102exceptionOrNullimpl(obj);
                if (r14 != null) {
                    cj.d("MediaExtractorDelegate", null, new vkc(uri, r14), 2);
                    openFileDescriptor.close();
                }
                Result.m98boximpl(obj);
                return;
            }
            return;
        }
        this.f11729a.setDataSource(context, uri, (Map<String, String>) null);
    }
}
