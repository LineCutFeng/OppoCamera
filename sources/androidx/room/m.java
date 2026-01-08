package androidx.room;

import android.content.ContentValues;
import androidx.arch.core.util.Function;
import androidx.room.AutoClosingRoomOpenHelper;
import androidx.sqlite.db.SupportSQLiteDatabase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f341a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ContentValues c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Object[] e;

    public /* synthetic */ m(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        this.f341a = str;
        this.b = i;
        this.c = contentValues;
        this.d = str2;
        this.e = objArr;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.m(this.f341a, this.b, this.c, this.d, this.e, (SupportSQLiteDatabase) obj);
    }
}
