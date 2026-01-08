package com.oplus.gallery.business_lib.supertext;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.e32;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ysd;
import com.oplus.channel.client.utils.Constants;
import com.oplus.supertext.ostatic.DeviceType;
import com.oplus.supertext.ostatic.SuperTextStatic;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextOcrAbility.kt */
/* loaded from: classes8.dex */
public final class SuperTextOcrAbility {

    /* renamed from: a  reason: collision with root package name */
    public final SuperTextStatic f13599a;

    /* compiled from: SuperTextOcrAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/supertext/SuperTextOcrAbility$EngineDeviceType;", "", "(Ljava/lang/String;I)V", "CPU", "GPU", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class EngineDeviceType extends Enum<EngineDeviceType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EngineDeviceType[] $VALUES;
        public static final EngineDeviceType CPU = new EngineDeviceType("CPU", 0);
        public static final EngineDeviceType GPU = new EngineDeviceType("GPU", 1);

        private static final /* synthetic */ EngineDeviceType[] $values() {
            return new EngineDeviceType[]{CPU, GPU};
        }

        static {
            EngineDeviceType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EngineDeviceType(String str, int i) {
        }

        public static EnumEntries<EngineDeviceType> getEntries() {
            return $ENTRIES;
        }

        public static EngineDeviceType valueOf(String str) {
            return (EngineDeviceType) Enum.valueOf(EngineDeviceType.class, str);
        }

        public static EngineDeviceType[] values() {
            return (EngineDeviceType[]) $VALUES.clone();
        }
    }

    public SuperTextOcrAbility(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13599a = new SuperTextStatic(context);
    }

    public final void a(Bitmap bitmap, EngineDeviceType engineDeviceType, EngineDeviceType engineDeviceType2, SuperTextStatic.a aVar) {
        Object obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(engineDeviceType, "engineDetectType");
        Intrinsics.checkNotNullParameter(engineDeviceType2, "engineRecognizeType");
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        kg8.e("SuperTextOcrAbility", "ocrBitmap: ", null);
        b(engineDeviceType, engineDeviceType2);
        try {
            Result.Companion companion = Result.Companion;
            SuperTextStatic superTextStatic = this.f13599a;
            superTextStatic.getClass();
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            SuperTextStatic.a(superTextStatic, new e32(superTextStatic.b, bitmap), aVar, true, superTextStatic.l);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.o("SuperTextOcrAbility", "ocrBitmap, fail:" + r5.getMessage(), null);
            aVar.onError(1002);
        }
    }

    public final void b(EngineDeviceType engineDeviceType, EngineDeviceType engineDeviceType2) {
        DeviceType deviceType;
        DeviceType deviceType2;
        EngineDeviceType engineDeviceType3 = EngineDeviceType.GPU;
        if (engineDeviceType == engineDeviceType3) {
            deviceType = DeviceType.GPU;
        } else {
            deviceType = DeviceType.CPU;
        }
        SuperTextStatic superTextStatic = this.f13599a;
        superTextStatic.getClass();
        Intrinsics.checkNotNullParameter(deviceType, "type");
        Lazy lazy = superTextStatic.c;
        ysd ysd = (ysd) lazy.getValue();
        ysd.getClass();
        Intrinsics.checkNotNullParameter(deviceType, "<set-?>");
        ysd.g = deviceType;
        if (engineDeviceType2 == engineDeviceType3) {
            deviceType2 = DeviceType.GPU;
        } else {
            deviceType2 = DeviceType.CPU;
        }
        Intrinsics.checkNotNullParameter(deviceType2, "type");
        ysd ysd2 = (ysd) lazy.getValue();
        ysd2.getClass();
        Intrinsics.checkNotNullParameter(deviceType2, "<set-?>");
        ysd2.h = deviceType2;
    }
}
