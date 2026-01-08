package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumSetModel.kt */
@SourceDebugExtension({"SMAP\nAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/SingleAlbumSetModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
/* loaded from: classes9.dex */
public final class hrk extends vi0 {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Boolean> f5190a;
    public final dh0 b;
    public final vi0 c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hrk(a<?> aVar, Function0<Boolean> function0) {
        super(aVar.getModelType(), false, 2, null);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(function0, "isAlbumValid");
        this.f5190a = function0;
        if (aVar instanceof vi0) {
            vi0 vi0 = (vi0) aVar;
            setMediaSet(vi0.getPackedMediaSet());
            this.c = vi0;
            this.b = null;
        } else if (aVar instanceof dh0) {
            dh0 dh0 = (dh0) aVar;
            setMediaSet(dh0.getPackedMediaSet());
            this.b = dh0;
            this.c = null;
        } else {
            throw new IllegalArgumentException("model type error!");
        }
    }

    public final a<?> e() {
        a<?> aVar = this.b;
        if (aVar == null) {
            aVar = this.c;
        }
        if (aVar != null) {
            return aVar;
        }
        throw new NullPointerException("model must no be null !");
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        return this.f5190a.invoke().booleanValue() ? 1 : 0;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final List<wmc> getCoverItems() {
        List<wmc> listOf;
        wmc mediaSet = getMediaSet();
        if (mediaSet == null || (listOf = CollectionsKt.listOf(mediaSet)) == null) {
            return CollectionsKt.emptyList();
        }
        return listOf;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final Bundle getDetails() {
        return e().getDetails();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<wmc> getItems(int i, int i2) {
        List<wmc> listOf;
        if (i < 0 || i >= 1 || i2 > 1) {
            return CollectionsKt.emptyList();
        }
        wmc mediaSet = getMediaSet();
        if (mediaSet == null || (listOf = CollectionsKt.listOf(mediaSet)) == null) {
            return CollectionsKt.emptyList();
        }
        return listOf;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final String getName() {
        return e().getName();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final Bundle getSpecifiedCount() {
        return e().getSpecifiedCount();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        return e().reload();
    }
}
