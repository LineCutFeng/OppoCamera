package com.oplus.gallery.photoeditor.editingvvm.sticker.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.oplus.aiunit.vision.o9l;
import com.oplus.aiunit.vision.q9l;
import com.oplus.aiunit.vision.y9l;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StickerDatabase.kt */
@Database(entities = {StickerItem.class, o9l.class}, exportSchema = false, version = 4)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/db/StickerDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Companion", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class StickerDatabase extends RoomDatabase {

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f15028a = new Companion();
    public static final StickerDatabase$Companion$MIGRATION_3_4$1 b = new StickerDatabase$Companion$MIGRATION_3_4$1();
    public static volatile StickerDatabase c;

    /* compiled from: StickerDatabase.kt */
    @SourceDebugExtension({"SMAP\nStickerDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerDatabase.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/db/StickerDatabase$Companion\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,144:1\n81#2:145\n*S KotlinDebug\n*F\n+ 1 StickerDatabase.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/db/StickerDatabase$Companion\n*L\n139#1:145\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class Companion {
        public static void b(boolean z) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
            yla yla = (yla) ((GalleryApplication) context).a(yla.class);
            if (yla != null) {
                yla.H6(z);
            }
        }

        public final StickerDatabase a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StickerDatabase stickerDatabase = StickerDatabase.c;
            if (stickerDatabase == null) {
                synchronized (this) {
                    RoomDatabase build = Room.databaseBuilder(context.getApplicationContext(), StickerDatabase.class, "sticker.db").createFromAsset("sticker/local_sticker.db").fallbackToDestructiveMigrationFrom(2).addCallback(new StickerDatabase$Companion$getDatabase$1$instance$1()).addMigrations(StickerDatabase.b).build();
                    Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                    stickerDatabase = (StickerDatabase) build;
                    StickerDatabase.c = stickerDatabase;
                }
            }
            return stickerDatabase;
        }
    }

    public abstract q9l c();

    public abstract y9l d();
}
