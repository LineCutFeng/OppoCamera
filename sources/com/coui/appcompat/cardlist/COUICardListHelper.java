package com.coui.appcompat.cardlist;

import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.list.ConfigurationChangedListener;
import com.coui.appcompat.preference.COUICardSupportInterface;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class COUICardListHelper {
    public static final int FULL = 4;
    public static final int HEAD = 1;
    public static final int MIDDLE = 2;
    public static final int NONE = 0;
    public static final int TAIL = 3;

    public static int getPositionInGroup(int i, int i2) {
        if (i == 1) {
            return 4;
        }
        if (i2 == 0) {
            return 1;
        }
        return i2 == i - 1 ? 3 : 2;
    }

    private static boolean isSupportCard(PreferenceGroup preferenceGroup, Preference preference) {
        if (preferenceGroup instanceof PreferenceScreen) {
            if (!(preference instanceof COUICardSupportInterface) || !((COUICardSupportInterface) preference).isSupportCardUse()) {
                return false;
            }
            return true;
        } else if (preference instanceof PreferenceCategory) {
            return false;
        } else {
            return true;
        }
    }

    public static void refreshCardBg(View view, int i) {
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).refreshCardBg(i);
        }
    }

    public static void setConfigurationChangeListener(View view, ConfigurationChangedListener configurationChangedListener) {
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setConfigurationChangeListener(configurationChangedListener);
        }
    }

    public static void setItemCardBackground(View view, int i) {
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setPositionInGroup(i);
        }
    }

    public static int getPositionInGroup(Preference preference) {
        PreferenceGroup parent = preference.getParent();
        int i = 0;
        if (parent == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < parent.getPreferenceCount(); i2++) {
            Preference preference2 = parent.getPreference(i2);
            if (preference2.isVisible()) {
                arrayList.add(preference2);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            } else if (preference == arrayList.get(i3)) {
                i = i3;
                break;
            } else {
                i3++;
            }
        }
        Preference preference3 = null;
        Preference preference4 = i > 0 ? (Preference) arrayList.get(i - 1) : null;
        if (i < size - 1) {
            preference3 = (Preference) arrayList.get(i + 1);
        }
        int i4 = (preference4 == null || !isSupportCard(parent, preference4)) ? 1 : 2;
        if (preference3 == null || !isSupportCard(parent, preference3)) {
            return i4 == 1 ? 4 : 3;
        }
        return i4;
    }
}
