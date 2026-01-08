package androidx.room;

import androidx.arch.core.util.Function;
import androidx.room.AutoClosingRoomOpenHelper;
import androidx.sqlite.db.SupportSQLiteDatabase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f329a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object[] c;

    public /* synthetic */ e(String str, String str2, Object[] objArr) {
        this.f329a = str;
        this.b = str2;
        this.c = objArr;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.n(this.f329a, this.b, this.c, (SupportSQLiteDatabase) obj);
    }
}
