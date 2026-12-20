/*
 * [去混淆] 原类: a.a.a.c.a.D
 * [去混淆] 新类: mx.addon.manager.FriendGroupList
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;

import java.util.ArrayList;

class FriendGroupList extends ArrayList {
    // [field-restore] restored from original class
    mx.addon.manager.FriendManager mJ;


    FriendGroupList(final FriendManager this$0) {
        this.mJ = this$0;
        this.add(this.mJ.A);
    }
}
