package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import com.oplus.gallery.photoeditor.editingvvm.output.ContentEditFileProcessType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class pme extends Lambda implements Function0<String> {
    final /* synthetic */ ContentEditFileProcessType $contentEditFileProcessType;
    final /* synthetic */ ArrayMap<String, Object> $data;
    final /* synthetic */ Ref.ObjectRef<yh7> $parametricData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pme(ArrayMap<String, Object> arrayMap, Ref.ObjectRef<yh7> objectRef, ContentEditFileProcessType contentEditFileProcessType) {
        super(0);
        this.$data = arrayMap;
        this.$parametricData = objectRef;
        this.$contentEditFileProcessType = contentEditFileProcessType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectForSaveData] saveType=" + this.$data.get("KEY_SAVE_TYPE") + ", processType=" + this.$data.get("KEY_ORIGIN_FILE_PROCESS_TYPE") + ", parametricData=" + this.$parametricData.element + ", contentEditFileProcessType=" + this.$contentEditFileProcessType;
    }
}
