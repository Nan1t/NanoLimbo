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

package ua.nanit.limbo.connection;

import lombok.Data;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.UUID;

@Data
public class GameProfile {

    @Nullable
    private UUID uuid;
    @Nullable
    private String username;
    @Nullable
    private Textures textures;

    /**
     * The skin and cape of the player. Clients only show them with Mojang's signature.
     */
    public record Textures(String value, @Nullable String signature) {
    }
}
