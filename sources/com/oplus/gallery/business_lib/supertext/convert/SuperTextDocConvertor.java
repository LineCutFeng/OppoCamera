package com.oplus.gallery.business_lib.supertext.convert;

import android.content.Context;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.tt7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextDocConvertor.kt */
@SourceDebugExtension({"SMAP\nSuperTextDocConvertor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextDocConvertor.kt\ncom/oplus/gallery/business_lib/supertext/convert/SuperTextDocConvertor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1549#2:267\n1620#2,3:268\n1#3:271\n*S KotlinDebug\n*F\n+ 1 SuperTextDocConvertor.kt\ncom/oplus/gallery/business_lib/supertext/convert/SuperTextDocConvertor\n*L\n172#1:267\n172#1:268,3\n*E\n"})
/* loaded from: classes8.dex */
public final class SuperTextDocConvertor implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13603a;
    public tt7 b;

    /* compiled from: SuperTextDocConvertor.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13604a;

        static {
            int[] iArr = new int[DocumentType.values().length];
            try {
                iArr[DocumentType.WORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DocumentType.PPT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DocumentType.EXCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13604a = iArr;
        }
    }

    public SuperTextDocConvertor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13603a = context;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:66:0x02e0, code lost:
        if (r1 != false) goto L_0x02e2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x02d7  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(byte[] r22, com.oplus.gallery.business_lib.supertext.convert.DocumentType r23, java.lang.String r24, java.lang.String r25, com.oplus.aiunit.vision.eq5 r26) {
        /*
        // Method dump skipped, instructions count: 1131
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.supertext.convert.SuperTextDocConvertor.a(byte[], com.oplus.gallery.business_lib.supertext.convert.DocumentType, java.lang.String, java.lang.String, com.oplus.aiunit.vision.eq5):void");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        tt7 tt7 = this.b;
        if (tt7 != null) {
            pv7.q(tt7);
            this.b = null;
        }
    }
}
