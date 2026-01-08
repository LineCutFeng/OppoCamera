package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel;
import java.util.Map;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class bkk implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2413a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bkk(Object obj, int i) {
        this.f2413a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f2413a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ShortcutAlbumSetModel.moveInShortcutAlbumSet$lambda$8$lambda$6((ContentValues[]) obj2, (Void) obj);
            default:
                Void r2 = (Void) obj;
                Object obj3 = fp7.u;
                return (ContentValues) ((Map.Entry) obj2).getValue();
        }
    }
}
