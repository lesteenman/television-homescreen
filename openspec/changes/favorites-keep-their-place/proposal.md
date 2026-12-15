## Why

Netflix "kept disappearing" from Favorites. The stored favorite was never lost: since `show-rows`, an app with a show row is left out of the Favorites row, and since `kids-and-grown-ups` a row comes and goes with the mode. Netflix only has kids' shows, so it sat in Favorites in the evening and vanished from it at 05:00. To the family that looks like the favorite being removed.

## What Changes

- A favorite stays in the Favorites row whatever the mode, also when its app has a show row. In that mode the app appears twice: as the row's first tile and in Favorites.
- Replaces `show-rows` decision "an app with a show row is left out of the Favorites row" (design.md, 2026-10-28) and its scenario "Show row replaces the favorite tile".

- The long-press menu lists "Remove from favorites" last, and focus starts on a harmless item (Move left/right or App info). Before, Remove had initial focus, so holding OK on a favorite and pressing OK once more removed it: the only way the code removes a favorite other than uninstalling the app, and an easy one for children.

## Impact

- `homeUiState` in `HomeViewModel.kt`; `AppActionSheet.kt`; `ShowRowsTest`.
