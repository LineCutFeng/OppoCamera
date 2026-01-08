package com.oplus.gallery.business_lib.util.draganddrop;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.q62;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.tw5;
import com.oplus.aiunit.vision.uw5;
import com.oplus.aiunit.vision.vw5;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DropPresenter.kt */
@SourceDebugExtension({"SMAP\nDropPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropPresenter.kt\ncom/oplus/gallery/business_lib/util/draganddrop/DropPresenter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n37#2,2:403\n1855#3,2:405\n17#4,6:407\n1#5:413\n*S KotlinDebug\n*F\n+ 1 DropPresenter.kt\ncom/oplus/gallery/business_lib/util/draganddrop/DropPresenter\n*L\n105#1:403,2\n145#1:405,2\n170#1:407,6\n*E\n"})
/* loaded from: classes8.dex */
public final class DropPresenter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13718a;
    public final ArrayList b = new ArrayList();

    /* compiled from: DropPresenter.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/util/draganddrop/DropPresenter$DropCode;", "", "(Ljava/lang/String;I)V", "CODE_SUCCESS", "CODE_NO_SAPCE", "CODE_ALL_FAIL", "CODE_PART_FAIL", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class DropCode extends Enum<DropCode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DropCode[] $VALUES;
        public static final DropCode CODE_SUCCESS = new DropCode("CODE_SUCCESS", 0);
        public static final DropCode CODE_NO_SAPCE = new DropCode("CODE_NO_SAPCE", 1);
        public static final DropCode CODE_ALL_FAIL = new DropCode("CODE_ALL_FAIL", 2);
        public static final DropCode CODE_PART_FAIL = new DropCode("CODE_PART_FAIL", 3);

        private static final /* synthetic */ DropCode[] $values() {
            return new DropCode[]{CODE_SUCCESS, CODE_NO_SAPCE, CODE_ALL_FAIL, CODE_PART_FAIL};
        }

        static {
            DropCode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DropCode(String str, int i) {
        }

        public static EnumEntries<DropCode> getEntries() {
            return $ENTRIES;
        }

        public static DropCode valueOf(String str) {
            return (DropCode) Enum.valueOf(DropCode.class, str);
        }

        public static DropCode[] values() {
            return (DropCode[]) $VALUES.clone();
        }
    }

    /* compiled from: DropPresenter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$filePath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q62.a(que.b, this.$filePath, new StringBuilder("clearTmpFile delete file failed, filePath: "));
        }
    }

    /* compiled from: DropPresenter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $count;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef) {
            super(0);
            this.$count = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "clearTmpFile, count: " + this.$count.element;
        }
    }

    public static String c(String str, String str2) {
        boolean z;
        String str3;
        int i;
        String p = com.oplus.gallery.standard_lib.file.utils.a.p(str2);
        if (str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (i = StringsKt__StringsKt.lastIndexOf$default(str2, ".", 0, false, 6, (Object) null)) <= -1 || i >= str2.length()) {
            str3 = str2;
        } else {
            str3 = str2.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(str3, "substring(...)");
        }
        StringBuffer stringBuffer = new StringBuffer(str3);
        StringBuffer stringBuffer2 = new StringBuffer(str);
        stringBuffer2.append(tt7.c);
        stringBuffer2.append(str2);
        String stringBuffer3 = stringBuffer2.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer3, "toString(...)");
        while (pv7.w(stringBuffer3)) {
            stringBuffer.append("_1");
            StringBuffer stringBuffer4 = new StringBuffer(str);
            stringBuffer4.append(tt7.c);
            stringBuffer4.append(stringBuffer);
            stringBuffer4.append(".");
            stringBuffer4.append(p);
            stringBuffer3 = stringBuffer4.toString();
            Intrinsics.checkNotNullExpressionValue(stringBuffer3, "toString(...)");
        }
        return stringBuffer3;
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [T, com.oplus.gallery.foundation.util.storage.OplusEnvironment$StorageType] */
    /* JADX WARN: Type inference failed for: r12v4, types: [T, com.oplus.gallery.foundation.util.storage.OplusEnvironment$StorageType] */
    public final boolean a(String str, ArrayList arrayList) {
        Object obj;
        Unit unit;
        Ref.LongRef longRef = new Ref.LongRef();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            if (this.f13718a) {
                kg8.c("DropPresenter", 3, uw5.INSTANCE);
                break;
            }
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                InputStream openInputStream = context.getContentResolver().openInputStream((Uri) pair.getSecond());
                if (openInputStream != null) {
                    longRef.element += (long) openInputStream.available();
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(openInputStream, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.s("DropPresenter", 3, null, new vw5(r3), 4);
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = OplusEnvironment.StorageType.SDCARD_STORAGE;
        if (OplusEnvironment.q(str)) {
            objectRef.element = OplusEnvironment.StorageType.PHONE_STORAGE;
        }
        kg8.c("DropPresenter", 3, new tw5(currentTimeMillis2, longRef, objectRef));
        return StorageLimitHelper.f((OplusEnvironment.StorageType) objectRef.element, longRef.element);
    }

    @WorkerThread
    public final void b() {
        Ref.IntRef intRef = new Ref.IntRef();
        ArrayList arrayList = this.b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            GalleryFileProvider.Companion.getClass();
            String a2 = GalleryFileProvider.a.a((Uri) ((Pair) it.next()).getSecond());
            if (a2 != null) {
                tt7 tt7 = new tt7(a2);
                if (tt7.e()) {
                    if (tt7.d()) {
                        intRef.element++;
                    } else {
                        kg8.H("DropPresenter", 3, new a(a2));
                    }
                }
            }
        }
        kg8.c("DropPresenter", 3, new b(intRef));
        arrayList.clear();
    }
}
