/*
 * Copyright (C) 2020 Nan1t
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package ua.nanit.limbo.protocol.packets.play;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import ua.nanit.limbo.protocol.ByteMessage;
import ua.nanit.limbo.protocol.PacketOut;
import ua.nanit.limbo.protocol.registry.Version;

/**
 * The entity data packet, only used to show every outer layer of the player's own skin, such as the hat and jacket.
 * Clients hide them until the server says otherwise. For 1.8+ clients.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PacketSkinLayers implements PacketOut {

    private static final int ALL_LAYERS = 0x7F;

    private int entityId;

    @Override
    public void encode(@NonNull ByteMessage msg, @NonNull Version version) {
        msg.writeVarInt(this.entityId);
        // The type is a byte, which is 0 in every version
        if (version.less(Version.V1_9)) {
            msg.writeByte(getIndex(version));
            msg.writeByte(ALL_LAYERS);
            msg.writeByte(0x7F);
            return;
        }
        msg.writeByte(getIndex(version));
        msg.writeByte(0);
        msg.writeByte(ALL_LAYERS);
        msg.writeByte(0xFF);
    }

    private static int getIndex(@NonNull Version version) {
        if (version.moreOrEqual(Version.V1_21_9)) {
            return 16;
        } else if (version.moreOrEqual(Version.V1_17)) {
            return 17;
        } else if (version.moreOrEqual(Version.V1_15)) {
            return 16;
        } else if (version.moreOrEqual(Version.V1_14)) {
            return 15;
        } else if (version.moreOrEqual(Version.V1_10)) {
            return 13;
        } else if (version.moreOrEqual(Version.V1_9)) {
            return 12;
        }
        return 10;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }
}
