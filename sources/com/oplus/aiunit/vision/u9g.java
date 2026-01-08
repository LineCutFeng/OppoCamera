package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
/* loaded from: classes8.dex */
public final class u9g extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ String $fileName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u9g(String str) {
        super(1);
        this.$fileName = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        gm5 gm5 = gm5.f4648a;
        if (i == -4) {
            String a2 = gm5.a(this.$fileName);
            kg8.o("PhotoMenuGetVideoFrameActionRule", "[saveCaptureIntoScreenShotAlbum] Failed to insert Exif to captured image '" + a2 + '\'', null);
        } else if (i == -3) {
            String a3 = gm5.a(this.$fileName);
            kg8.o("PhotoMenuGetVideoFrameActionRule", "[saveCaptureIntoScreenShotAlbum] Insert captured image '" + a3 + "' into local media failed, captured image missing for now in Gallery", null);
        } else if (i == -2) {
            String a4 = gm5.a(this.$fileName);
            kg8.o("PhotoMenuGetVideoFrameActionRule", "[saveCaptureIntoScreenShotAlbum] Cannot save captured image '" + a4 + "', because cache dir is not mounted yet", null);
        } else if (i == -1) {
            String a5 = gm5.a(this.$fileName);
            kg8.o("PhotoMenuGetVideoFrameActionRule", "[saveCaptureIntoScreenShotAlbum] Cannot save captured image '" + a5 + "', because no enough space", null);
        }
    }
}
