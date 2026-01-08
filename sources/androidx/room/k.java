package androidx.room;

import android.content.ContentValues;
import androidx.arch.core.util.Function;
import androidx.room.AutoClosingRoomOpenHelper;
import androidx.sqlite.db.SupportSQLiteDatabase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f339a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ContentValues c;

    public /* synthetic */ k(String str, int i, ContentValues contentValues) {
        this.f339a = str;
        this.b = i;
        this.c = contentValues;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.t0(this.f339a, this.b, this.c, (SupportSQLiteDatabase) obj);
    }
}
