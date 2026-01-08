package com.oplus.gallery.albumsetpage.personpet.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.oplus.aiunit.vision.hw4;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wrk;
import com.oplus.gallery.albumsetpage.R$array;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.R$string;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMeFragment;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMePanelDialog;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetRelationshipWithMeViewModel;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import com.oplus.gallery.business_lib.personpet.PersonPetRelationshipWithMeInfoData;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: PersonPetRelationShipWithMeFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/ui/PersonPetRelationShipWithMeFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelFragment$c;", "<init>", "()V", "RelationNameForTrack", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetRelationShipWithMeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetRelationShipWithMeFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetRelationShipWithMeFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,274:1\n1855#2,2:275\n13309#3,2:277\n*S KotlinDebug\n*F\n+ 1 PersonPetRelationShipWithMeFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetRelationShipWithMeFragment\n*L\n182#1:275,2\n251#1:277,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetRelationShipWithMeFragment extends TemplateFragment implements PanelFragment.c {
    public static final /* synthetic */ int k0 = 0;
    public COUIChipGroup d0;
    public String e0 = "";
    public int f0 = RelationShipType.NONE.ordinal();
    public wrk g0;
    public PanelFragment h0;
    public PersonPetRelationshipWithMeViewModel i0;
    public boolean j0;

    /* compiled from: PersonPetRelationShipWithMeFragment.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/ui/PersonPetRelationShipWithMeFragment$RelationNameForTrack;", "", "trackName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTrackName", "()Ljava/lang/String;", "NONE", "SELF", "DAD", "MOM", "MATE", "SON", "DAUGHTER", "GRANDFATHER", "GRANDMOTHER", "MATERNAL_GRANDFATHER", "MATERNAL_GRANDMOTHER", "OLDER_SISTER", "YOUNGER_SISTER", "OLDER_BROTHER", "YOUNGER_BROTHER", "RELATIVES", "FRIEND", "CLASSMATE", "COLLEAGUE", "PET", "OTHER", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class RelationNameForTrack extends Enum<RelationNameForTrack> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RelationNameForTrack[] $VALUES;
        private final String trackName;
        public static final RelationNameForTrack NONE = new RelationNameForTrack("NONE", 0, "None");
        public static final RelationNameForTrack SELF = new RelationNameForTrack("SELF", 1, "Myself");
        public static final RelationNameForTrack DAD = new RelationNameForTrack("DAD", 2, "Dad");
        public static final RelationNameForTrack MOM = new RelationNameForTrack("MOM", 3, "Mom");
        public static final RelationNameForTrack MATE = new RelationNameForTrack("MATE", 4, "Partner");
        public static final RelationNameForTrack SON = new RelationNameForTrack("SON", 5, "Son");
        public static final RelationNameForTrack DAUGHTER = new RelationNameForTrack("DAUGHTER", 6, "Daughter");
        public static final RelationNameForTrack GRANDFATHER = new RelationNameForTrack("GRANDFATHER", 7, "Grandpa(dad\\'sside)");
        public static final RelationNameForTrack GRANDMOTHER = new RelationNameForTrack("GRANDMOTHER", 8, "Grandma(dad\\'sside)");
        public static final RelationNameForTrack MATERNAL_GRANDFATHER = new RelationNameForTrack("MATERNAL_GRANDFATHER", 9, "Grandpa(mom\\'sside)");
        public static final RelationNameForTrack MATERNAL_GRANDMOTHER = new RelationNameForTrack("MATERNAL_GRANDMOTHER", 10, "Grandma(mom\\'sside)");
        public static final RelationNameForTrack OLDER_SISTER = new RelationNameForTrack("OLDER_SISTER", 11, "Oldersister");
        public static final RelationNameForTrack YOUNGER_SISTER = new RelationNameForTrack("YOUNGER_SISTER", 12, "Youngersister");
        public static final RelationNameForTrack OLDER_BROTHER = new RelationNameForTrack("OLDER_BROTHER", 13, "OlderBrother");
        public static final RelationNameForTrack YOUNGER_BROTHER = new RelationNameForTrack("YOUNGER_BROTHER", 14, "Youngerbrother");
        public static final RelationNameForTrack RELATIVES = new RelationNameForTrack("RELATIVES", 15, "Relative");
        public static final RelationNameForTrack FRIEND = new RelationNameForTrack("FRIEND", 16, "Friend");
        public static final RelationNameForTrack CLASSMATE = new RelationNameForTrack("CLASSMATE", 17, "Classmate");
        public static final RelationNameForTrack COLLEAGUE = new RelationNameForTrack("COLLEAGUE", 18, "Coworker");
        public static final RelationNameForTrack PET = new RelationNameForTrack("PET", 19, "Pet");
        public static final RelationNameForTrack OTHER = new RelationNameForTrack("OTHER", 20, "Other");

        private static final /* synthetic */ RelationNameForTrack[] $values() {
            return new RelationNameForTrack[]{NONE, SELF, DAD, MOM, MATE, SON, DAUGHTER, GRANDFATHER, GRANDMOTHER, MATERNAL_GRANDFATHER, MATERNAL_GRANDMOTHER, OLDER_SISTER, YOUNGER_SISTER, OLDER_BROTHER, YOUNGER_BROTHER, RELATIVES, FRIEND, CLASSMATE, COLLEAGUE, PET, OTHER};
        }

        static {
            RelationNameForTrack[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RelationNameForTrack(String str, int i, String str2) {
            this.trackName = str2;
        }

        public static EnumEntries<RelationNameForTrack> getEntries() {
            return $ENTRIES;
        }

        public static RelationNameForTrack valueOf(String str) {
            return (RelationNameForTrack) Enum.valueOf(RelationNameForTrack.class, str);
        }

        public static RelationNameForTrack[] values() {
            return (RelationNameForTrack[]) $VALUES.clone();
        }

        public final String getTrackName() {
            return this.trackName;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r1.f() == true) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void B3(com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMeFragment r3) {
        /*
            com.oplus.aiunit.vision.wrk r0 = r3.g0
            if (r0 == 0) goto L_0x001d
            com.oplus.aiunit.vision.hw4 r1 = r0.b
            if (r1 == 0) goto L_0x0010
            boolean r1 = r1.f()
            r2 = 1
            if (r1 != r2) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r2 = 0
        L_0x0011:
            if (r2 == 0) goto L_0x001a
            com.oplus.aiunit.vision.hw4 r0 = r0.b
            if (r0 == 0) goto L_0x001a
            r0.b()
        L_0x001a:
            r0 = 0
            r3.g0 = r0
        L_0x001d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMeFragment.B3(com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMeFragment):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        PanelFragment panelFragment = this.h0;
        if (panelFragment != null) {
            panelFragment.setMenuLeftBtnListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.s2f
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    PersonPetRelationShipWithMePanelDialog personPetRelationShipWithMePanelDialog;
                    int i = PersonPetRelationShipWithMeFragment.k0;
                    PanelFragment panelFragment2 = PanelFragment.this;
                    Intrinsics.checkNotNullParameter(panelFragment2, "$this_apply");
                    Intrinsics.checkNotNullParameter(menuItem, "it");
                    Fragment parentFragment = panelFragment2.getParentFragment();
                    if (parentFragment instanceof PersonPetRelationShipWithMePanelDialog) {
                        personPetRelationShipWithMePanelDialog = (PersonPetRelationShipWithMePanelDialog) parentFragment;
                    } else {
                        personPetRelationShipWithMePanelDialog = null;
                    }
                    if (personPetRelationShipWithMePanelDialog == null) {
                        return true;
                    }
                    personPetRelationShipWithMePanelDialog.dismiss();
                    return true;
                }
            });
            panelFragment.setMenuRightBtnListener(new MenuItem.OnMenuItemClickListener(this) { // from class: com.oplus.aiunit.vision.t2f
                public final /* synthetic */ PersonPetRelationShipWithMeFragment b;

                {
                    this.b = r2;
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    PersonPetRelationShipWithMePanelDialog personPetRelationShipWithMePanelDialog;
                    String str;
                    boolean z;
                    int i = PersonPetRelationShipWithMeFragment.k0;
                    PanelFragment panelFragment2 = PanelFragment.this;
                    Intrinsics.checkNotNullParameter(panelFragment2, "$this_apply");
                    PersonPetRelationShipWithMeFragment personPetRelationShipWithMeFragment = this.b;
                    Intrinsics.checkNotNullParameter(personPetRelationShipWithMeFragment, "this$0");
                    Intrinsics.checkNotNullParameter(menuItem, "it");
                    Fragment parentFragment = panelFragment2.getParentFragment();
                    if (parentFragment instanceof PersonPetRelationShipWithMePanelDialog) {
                        personPetRelationShipWithMePanelDialog = (PersonPetRelationShipWithMePanelDialog) parentFragment;
                    } else {
                        personPetRelationShipWithMePanelDialog = null;
                    }
                    PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel = personPetRelationShipWithMeFragment.i0;
                    if (personPetRelationshipWithMeViewModel != null && (str = personPetRelationshipWithMeViewModel.c) != null) {
                        if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.e0)) {
                            PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel2 = personPetRelationShipWithMeFragment.i0;
                            if (personPetRelationshipWithMeViewModel2 == null || personPetRelationshipWithMeViewModel2.d != personPetRelationShipWithMeFragment.f0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                kg8.c("PersonPetRelationShipWithMeFragment", 3, new v2f(str, personPetRelationShipWithMeFragment));
                                if (personPetRelationShipWithMePanelDialog != null) {
                                    personPetRelationShipWithMePanelDialog.dismiss();
                                }
                            }
                        }
                        PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel3 = personPetRelationShipWithMeFragment.i0;
                        if (personPetRelationshipWithMeViewModel3 != null) {
                            int i2 = personPetRelationshipWithMeViewModel3.d;
                            if (personPetRelationShipWithMePanelDialog != null) {
                                personPetRelationShipWithMePanelDialog.U1(i2, str);
                            }
                            if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(R$string.main_tab_album_set_text_none))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.NONE.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.self))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.SELF.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.dad))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.DAD.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.mom))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.MOM.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.mate))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.MATE.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.son))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.SON.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.daughter))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.DAUGHTER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.grandfather))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.GRANDFATHER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.grandmother))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.GRANDMOTHER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.maternal_grandfather))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.MATERNAL_GRANDFATHER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.maternal_grandmother))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.MATERNAL_GRANDMOTHER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.older_sister))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.OLDER_SISTER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.younger_sister))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.YOUNGER_SISTER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.older_brother))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.OLDER_BROTHER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.younger_brother))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.YOUNGER_BROTHER.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.relatives))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.RELATIVES.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.friend))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.FRIEND.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.classmate))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.CLASSMATE.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.colleague))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.COLLEAGUE.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.pet))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.PET.getTrackName();
                            } else if (Intrinsics.areEqual(str, personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.framework.datatmp.R$string.other))) {
                                str = PersonPetRelationShipWithMeFragment.RelationNameForTrack.OTHER.getTrackName();
                            }
                            fn0.h(null, null, null, null, null, str, 31);
                        }
                    } else if (personPetRelationShipWithMePanelDialog != null) {
                        personPetRelationShipWithMePanelDialog.U1(-1, panelFragment2.getResources().getString(R$string.main_tab_album_set_text_none));
                    }
                    if (personPetRelationShipWithMePanelDialog != null) {
                        personPetRelationShipWithMePanelDialog.dismiss();
                    }
                    return true;
                }
            });
        }
        this.d0 = (COUIChipGroup) view.findViewById(R$id.default_relationShip_chip_group);
        String[] stringArray = getResources().getStringArray(R$array.default_relationship_with_me);
        COUIChipGroup cOUIChipGroup = this.d0;
        if (cOUIChipGroup != null) {
            Intrinsics.checkNotNull(stringArray);
            for (String str : stringArray) {
                View inflate = getLayoutInflater().inflate(R$layout.peson_pet_relation_ship_with_me_item_chip_selection, (ViewGroup) cOUIChipGroup, false);
                Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.coui.appcompat.chip.COUIChip");
                COUIChip cOUIChip = (COUIChip) inflate;
                cOUIChip.setText(str);
                cOUIChip.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(cOUIChip, str) { // from class: com.oplus.aiunit.vision.q2f
                    public final /* synthetic */ COUIChip b;
                    public final /* synthetic */ String c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        int i;
                        Integer num;
                        int i2 = PersonPetRelationShipWithMeFragment.k0;
                        PersonPetRelationShipWithMeFragment personPetRelationShipWithMeFragment = PersonPetRelationShipWithMeFragment.this;
                        Intrinsics.checkNotNullParameter(personPetRelationShipWithMeFragment, "this$0");
                        COUIChip cOUIChip2 = this.b;
                        Intrinsics.checkNotNullParameter(cOUIChip2, "$this_apply");
                        String str2 = this.c;
                        Intrinsics.checkNotNullParameter(str2, "$it");
                        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
                        if (!personPetRelationShipWithMeFragment.j0) {
                            PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel = personPetRelationShipWithMeFragment.i0;
                            if (personPetRelationshipWithMeViewModel != null) {
                                personPetRelationshipWithMeViewModel.c = cOUIChip2.getText().toString();
                            }
                            PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel2 = personPetRelationShipWithMeFragment.i0;
                            if (personPetRelationshipWithMeViewModel2 != null) {
                                LinkedHashMap linkedHashMap2 = personPetRelationshipWithMeViewModel2.e;
                                if (linkedHashMap2 == null || (num = (Integer) linkedHashMap2.get(str2)) == null) {
                                    i = -1;
                                } else {
                                    i = num.intValue();
                                }
                                personPetRelationshipWithMeViewModel2.d = i;
                            }
                        }
                    }
                });
                cOUIChipGroup.addChip(cOUIChip, false);
            }
            cOUIChipGroup.setSelectionRequired(true);
            cOUIChipGroup.setSingleSelection(true);
        }
        COUIChipGroup cOUIChipGroup2 = this.d0;
        if (cOUIChipGroup2 != null) {
            Iterator<Integer> it = RangesKt.until(0, cOUIChipGroup2.getChipCount()).iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                COUIChip chipAt = cOUIChipGroup2.getChipAt(nextInt);
                if (this.f0 != RelationShipType.CUSTOM.ordinal() && Intrinsics.areEqual(chipAt.getText().toString(), this.e0)) {
                    this.j0 = true;
                    chipAt.setChecked(true);
                }
                PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel = this.i0;
                if (!(personPetRelationshipWithMeViewModel == null || (linkedHashMap = personPetRelationshipWithMeViewModel.e) == null)) {
                    linkedHashMap.put(chipAt.getText().toString(), Integer.valueOf(nextInt + 1));
                }
            }
        }
        this.j0 = false;
        TextView textView = (TextView) view.findViewById(R$id.custom_title);
        ((COUICardListSelectedItemLayout) view.findViewById(R$id.content_layout)).setOnClickListener(new View.OnClickListener(textView) { // from class: com.oplus.aiunit.vision.r2f
            public final /* synthetic */ TextView b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                boolean z;
                wrk wrk;
                boolean z2;
                boolean z3;
                Button button;
                COUIEditText cOUIEditText;
                Window e;
                COUIInputView cOUIInputView;
                Button button2;
                String str3;
                int i = PersonPetRelationShipWithMeFragment.k0;
                PersonPetRelationShipWithMeFragment personPetRelationShipWithMeFragment = PersonPetRelationShipWithMeFragment.this;
                Intrinsics.checkNotNullParameter(personPetRelationShipWithMeFragment, "this$0");
                u2f u2f = new u2f(personPetRelationShipWithMeFragment, this.b);
                PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel2 = personPetRelationShipWithMeFragment.i0;
                COUIEditText cOUIEditText2 = null;
                if (personPetRelationshipWithMeViewModel2 != null) {
                    str2 = personPetRelationshipWithMeViewModel2.b;
                } else {
                    str2 = null;
                }
                String str4 = "";
                if (personPetRelationShipWithMeFragment.f0 == RelationShipType.CUSTOM.ordinal()) {
                    PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel3 = personPetRelationShipWithMeFragment.i0;
                    if (personPetRelationshipWithMeViewModel3 != null) {
                        str3 = personPetRelationshipWithMeViewModel3.b;
                    } else {
                        str3 = null;
                    }
                    if (StringsKt__StringsJVMKt.equals$default(str3, str4, false, 2, null)) {
                        str2 = String.valueOf(personPetRelationShipWithMeFragment.e0);
                    }
                }
                Context requireContext = personPetRelationShipWithMeFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                Intrinsics.checkNotNullParameter(requireContext, "context");
                String string = personPetRelationShipWithMeFragment.getResources().getString(R$string.main_tab_album_set_text_custom);
                if (string == null) {
                    string = str4;
                }
                String string2 = personPetRelationShipWithMeFragment.getResources().getString(com.oplus.gallery.basebiz.R$string.enter_relationship_with_me);
                if (string2 == null) {
                    string2 = str4;
                }
                if (str2 != null) {
                    str4 = str2;
                }
                Integer valueOf = Integer.valueOf(com.oplus.gallery.basebiz.R$string.invalid_relationship_and_re_input);
                w2f w2f = new w2f(personPetRelationShipWithMeFragment, u2f);
                if (requireContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    requireContext = null;
                }
                wrk wrk2 = new wrk(requireContext);
                wrk2.d = string;
                wrk2.f = w2f;
                wrk2.e = str4;
                wrk2.g = valueOf;
                wrk2.h = null;
                wrk2.i = string2;
                wrk2.l = true;
                wrk2.j = 20;
                personPetRelationShipWithMeFragment.g0 = wrk2;
                FragmentActivity activity = personPetRelationShipWithMeFragment.getActivity();
                if (activity == null || (!activity.isFinishing() && !activity.isDestroyed())) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && (wrk = personPetRelationShipWithMeFragment.g0) != null) {
                    hw4 hw4 = wrk.b;
                    if (hw4 == null || !hw4.f()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        wrk.k = false;
                        hw4.a aVar = new hw4.a(wrk.f11829a);
                        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
                        cOUIAlertDialogBuilder.setPositiveButton(com.oplus.gallery.foundation.ui.R$string.common_save, (DialogInterface.OnClickListener) new wve(wrk, 1));
                        cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.foundation.ui.R$string.common_cancel, (DialogInterface.OnClickListener) new u7c());
                        aVar.c = new t84(wrk, 1);
                        aVar.j(wrk.d);
                        hw4 hw42 = new hw4(aVar);
                        hw42.k();
                        if (wrk.e.length() > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AlertDialog alertDialog = hw42.b;
                        if (alertDialog != null) {
                            button = alertDialog.getButton(-1);
                        } else {
                            button = null;
                        }
                        if (button != null) {
                            button.setEnabled(z3);
                        }
                        wrk.b = hw42;
                        if (!wrk.l) {
                            AlertDialog alertDialog2 = hw42.b;
                            if (alertDialog2 != null) {
                                button2 = alertDialog2.getButton(-1);
                            } else {
                                button2 = null;
                            }
                            if (button2 != null) {
                                button2.setOnClickListener(new urk(wrk, 0));
                            }
                        }
                        String str5 = wrk.e;
                        String str6 = wrk.i;
                        hw4 hw43 = wrk.b;
                        if (hw43 != null) {
                            int i2 = wrk.j;
                            COUIInputView cOUIInputView2 = (COUIInputView) hw43.c(com.oplus.gallery.foundation.ui.R$id.edit_text);
                            if (cOUIInputView2 != null) {
                                cOUIInputView2.setMaxCount(i2);
                            }
                        }
                        hw4 hw44 = wrk.b;
                        if (hw44 == null || (cOUIInputView = (COUIInputView) hw44.c(com.oplus.gallery.foundation.ui.R$id.edit_text)) == null) {
                            cOUIEditText = null;
                        } else {
                            cOUIEditText = cOUIInputView.getEditText();
                        }
                        if (Intrinsics.areEqual(cOUIEditText, wrk.c)) {
                            kg8.e("SingleEditWithCountDialog", "setEditText: inited,editText", null);
                        } else {
                            if (cOUIEditText != null) {
                                str5.getClass();
                                Context context = cOUIEditText.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                String string3 = context.getResources().getString(com.oplus.gallery.foundation.ui.R$string.common_toast_file_name_illegal);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                jyl.a(cOUIEditText, new fyl(string3));
                                jyl.a(cOUIEditText, new eyl(context.getResources().getString(com.oplus.gallery.foundation.ui.R$string.common_invalid_character) + "\n \\ / : * ? \" < > |"));
                                wrk.j = RangesKt.coerceAtLeast(str5.length(), 20);
                                cOUIEditText.setHint(str6);
                                cOUIEditText.setText(str5);
                                cOUIEditText.selectAll();
                                cOUIEditText.setOnClickListener(new lrk());
                                cOUIEditText.setOnEditorActionListener(
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01d0: INVOKE  
                                      (r4v9 'cOUIEditText' com.coui.appcompat.edittext.COUIEditText)
                                      (wrap: com.oplus.aiunit.vision.vrk : 0x01cd: CONSTRUCTOR  (r0v15 com.oplus.aiunit.vision.vrk A[REMOVE]) = (r9v3 'wrk' com.oplus.aiunit.vision.wrk) call: com.oplus.aiunit.vision.vrk.<init>(com.oplus.aiunit.vision.wrk):void type: CONSTRUCTOR)
                                     type: VIRTUAL call: android.widget.TextView.setOnEditorActionListener(android.widget.TextView$OnEditorActionListener):void in method: com.oplus.aiunit.vision.r2f.onClick(android.view.View):void, file: classes8.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:151)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.vrk, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                    	... 43 more
                                    */
                                /*
                                // Method dump skipped, instructions count: 519
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r2f.onClick(android.view.View):void");
                            }
                        });
                        if (this.f0 == RelationShipType.CUSTOM.ordinal()) {
                            textView.setText(this.e0);
                        }
                    }

                    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
                    public final int Z1() {
                        return R$layout.person_pet_relationship_with_me_layout;
                    }

                    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
                    public final void onCreate(Bundle bundle) {
                        PersonPetRelationshipWithMeInfoData personPetRelationshipWithMeInfoData;
                        String str;
                        PersonPetRelationshipWithMeInfoData personPetRelationshipWithMeInfoData2;
                        super.onCreate(bundle);
                        PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel = (PersonPetRelationshipWithMeViewModel) new ViewModelProvider(this).get(PersonPetRelationshipWithMeViewModel.class);
                        this.i0 = personPetRelationshipWithMeViewModel;
                        if (personPetRelationshipWithMeViewModel != null) {
                            Bundle arguments = getArguments();
                            if (arguments != null) {
                                personPetRelationshipWithMeInfoData2 = (PersonPetRelationshipWithMeInfoData) arguments.getParcelable("RelationshipWithMeInfoData.key");
                            } else {
                                personPetRelationshipWithMeInfoData2 = null;
                            }
                            personPetRelationshipWithMeViewModel.f13378a = personPetRelationshipWithMeInfoData2;
                        }
                        PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel2 = this.i0;
                        if (!(personPetRelationshipWithMeViewModel2 == null || (personPetRelationshipWithMeInfoData = personPetRelationshipWithMeViewModel2.f13378a) == null)) {
                            if (Intrinsics.areEqual(personPetRelationshipWithMeInfoData.getRelationshipName(), "")) {
                                str = getResources().getString(R$string.main_tab_album_set_text_none);
                            } else {
                                str = personPetRelationshipWithMeInfoData.getRelationshipName();
                            }
                            this.e0 = str;
                            this.f0 = personPetRelationshipWithMeInfoData.getRelationShipType();
                        }
                        PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel3 = this.i0;
                        if (personPetRelationshipWithMeViewModel3 != null) {
                            personPetRelationshipWithMeViewModel3.c = this.e0;
                        }
                        if (personPetRelationshipWithMeViewModel3 != null) {
                            personPetRelationshipWithMeViewModel3.d = this.f0;
                        }
                    }

                    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelFragment.c
                    public final void s1(PanelFragment panelFragment) {
                        this.h0 = panelFragment;
                    }
                }
