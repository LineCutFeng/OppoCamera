package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FileUtils;

/* compiled from: PhotoAISceneryViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoAISceneryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoAISceneryViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/scenery/PhotoAISceneryViewModel$isItemChanged$isTagFlagContainsOlive$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
/* loaded from: classes8.dex */
public final class h6f extends Lambda implements Function1<Long, Boolean> {
    public static final h6f INSTANCE = new h6f();

    public h6f() {
        super(1);
    }

    public final Boolean invoke(Long l) {
        boolean z = false;
        if (l != null && (l.longValue() & FileUtils.ONE_GB) == FileUtils.ONE_GB) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
