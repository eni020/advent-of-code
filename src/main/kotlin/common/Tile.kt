package common

enum class Tile(
    val value: Char,
    val direction: Direction,
) {
    PIPE('|', Direction(up = true, down = true, left = false, right = false)),
    HYPHEN('-', Direction(up = false, down = false, left = true, right = true)),
    CHAR_L('L', Direction(up = true, down = false, left = false, right = true)),
    CHAR_J('J', Direction(up = true, down = false, left = true, right = false)),
    CHAR_7('7', Direction(up = false, down = true, left = true, right = false)),
    CHAR_F('F', Direction(up = false, down = true, left = false, right = true));

    companion object {
        fun getMap() : Map<Char, Direction> {
            return Tile.entries.associate { it.value to it.direction }
        }
    }
}
