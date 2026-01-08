package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import com.oplus.gallery.addon.graphics.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVM.kt */
@SourceDebugExtension({"SMAP\nOliveVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$getInputBitmap$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2607:1\n1#2:2608\n*E\n"})
/* loaded from: classes10.dex */
public final class p4e extends Lambda implements Function2<Bitmap, rba, Unit> {
    final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;
    final /* synthetic */ Function1<Bitmap, Unit> $resultCallback;
    final /* synthetic */ h this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p4e(Ref.ObjectRef<Bitmap> objectRef, h hVar, Function1<? super Bitmap, Unit> function1) {
        super(2);
        this.$resultBitmap = objectRef;
        this.this$0 = hVar;
        this.$resultCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
        invoke(bitmap, rba);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(Bitmap bitmap, rba rba) {
        Gainmap gainmap;
        Bitmap bitmap2 = null;
        if (rba != null) {
            IHdrMetadataPack metadata = rba.getMetadata();
            Intrinsics.checkNotNull(metadata, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack");
            gainmap = a.d(rba.f(), ((UHdrMetadataPack) metadata).getMetadata());
        } else {
            gainmap = null;
        }
        Ref.ObjectRef<Bitmap> objectRef = this.$resultBitmap;
        T t = bitmap;
        if (gainmap != null) {
            h hVar = this.this$0;
            List<String> list = h.Q;
            hVar.getClass();
            t = bitmap != null ? (Bitmap) ne8.b(new h4e(bitmap, gainmap)) : 0;
        }
        objectRef.element = t;
        Function1<Bitmap, Unit> function1 = this.$resultCallback;
        Bitmap bitmap3 = this.$resultBitmap.element;
        if (bitmap3 != null) {
            h hVar2 = this.this$0;
            List<String> list2 = h.Q;
            bitmap2 = hVar2.x(bitmap3);
        }
        function1.invoke(bitmap2);
    }
}
