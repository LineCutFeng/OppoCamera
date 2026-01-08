package com.oplus.gallery.albumsetpage.picked.viewmodel;

import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.language.Soundex;

/* compiled from: PickedAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<Unit> {
    final /* synthetic */ PickedAlbumSetType $albumSetType;
    final /* synthetic */ String $entrance;
    final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<wmc> $model;
    final /* synthetic */ String $modelType;
    final /* synthetic */ PickedAlbumSetViewModel this$0;

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* renamed from: com.oplus.gallery.albumsetpage.picked.viewmodel.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0630a extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ String $entrance;
        final /* synthetic */ List<wmc> $mediaSetList;
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<wmc> $model;
        final /* synthetic */ String $modelType;
        final /* synthetic */ boolean $needUpdateData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0630a(String str, int i, List<wmc> list, String str2, boolean z, com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar) {
            super(0);
            this.$modelType = str;
            this.$count = i;
            this.$mediaSetList = list;
            this.$entrance = str2;
            this.$needUpdateData = z;
            this.$model = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onRunning.end type=");
            sb.append(this.$modelType);
            sb.append(",count=");
            sb.append(this.$count);
            sb.append(Soundex.SILENT_MARKER);
            List<wmc> list = this.$mediaSetList;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            sb.append(",from=");
            sb.append(this.$entrance);
            sb.append(",isUpdate=");
            sb.append(this.$needUpdateData);
            sb.append(",model=");
            sb.append(this.$model);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, PickedAlbumSetViewModel pickedAlbumSetViewModel, String str, PickedAlbumSetType pickedAlbumSetType, String str2) {
        super(0);
        this.$model = aVar;
        this.this$0 = pickedAlbumSetViewModel;
        this.$modelType = str;
        this.$albumSetType = pickedAlbumSetType;
        this.$entrance = str2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:130:0x0188 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r5v14. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.List] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
        // Method dump skipped, instructions count: 725
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.picked.viewmodel.a.invoke():void");
    }
}
