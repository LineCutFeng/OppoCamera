package com.oplus.andes.photos.kit.search.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import com.oplus.aiunit.vision.ajc;
import com.oplus.aiunit.vision.gjc;
import com.oplus.aiunit.vision.j4i;
import com.oplus.aiunit.vision.l25;
import com.oplus.aiunit.vision.ou0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AndesRoomDatabase.kt */
@Database(entities = {gjc.class, j4i.class}, exportSchema = false, version = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/andes/photos/kit/search/db/AndesRoomDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "libsearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public abstract class AndesRoomDatabase extends RoomDatabase {
    public static volatile AndesRoomDatabase b;

    /* renamed from: a  reason: collision with root package name */
    public static final a f13208a = new a();
    public static final AndesRoomDatabase$Companion$sRoomDatabaseCallback$1 c = new AndesRoomDatabase$Companion$sRoomDatabaseCallback$1();

    /* compiled from: AndesRoomDatabase.kt */
    @SourceDebugExtension({"SMAP\nAndesRoomDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndesRoomDatabase.kt\ncom/oplus/andes/photos/kit/search/db/AndesRoomDatabase$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class a {
        public static AndesRoomDatabase a(Context context) {
            RoomDatabase.Builder enableMultiInstanceInvalidation = Room.databaseBuilder(context.getApplicationContext(), AndesRoomDatabase.class, "andes_search.db").addCallback(AndesRoomDatabase.c).fallbackToDestructiveMigration().enableMultiInstanceInvalidation();
            Migration[] migrationArr = (Migration[]) l25.f6592a.toArray(new Migration[0]);
            RoomDatabase build = enableMultiInstanceInvalidation.addMigrations((Migration[]) Arrays.copyOf(migrationArr, migrationArr.length)).fallbackToDestructiveMigration().allowMainThreadQueries().build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return (AndesRoomDatabase) build;
        }

        @JvmStatic
        public final AndesRoomDatabase b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AndesRoomDatabase andesRoomDatabase = AndesRoomDatabase.b;
            if (andesRoomDatabase == null) {
                synchronized (this) {
                    andesRoomDatabase = AndesRoomDatabase.b;
                    if (andesRoomDatabase == null) {
                        a aVar = AndesRoomDatabase.f13208a;
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        AndesRoomDatabase a2 = a(applicationContext);
                        AndesRoomDatabase.b = a2;
                        andesRoomDatabase = a2;
                    }
                }
            }
            return andesRoomDatabase;
        }
    }

    public abstract ou0 c();

    public abstract ajc d();
}
