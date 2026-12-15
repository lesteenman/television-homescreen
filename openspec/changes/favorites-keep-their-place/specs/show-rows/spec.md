## MODIFIED Requirements

### Requirement: One row per app with shows
For each config row whose app is installed, the home screen SHALL show a horizontally scrollable row. Its first tile is the app's banner card and its following tiles are the configured shows, in config order. Show rows SHALL appear directly below the header, above Favorites and All apps, so the first row's app tile has initial focus. Rows for apps that aren't installed SHALL be hidden. A favorite SHALL stay in the Favorites row whether or not its app also has a show row, so switching modes never moves or hides a favorite.

#### Scenario: Row layout
- **WHEN** the config has two Netflix shows and Netflix is installed
- **THEN** a row shows the Netflix app tile followed by the two show tiles

#### Scenario: App not installed
- **WHEN** a config row names an app that isn't installed
- **THEN** no row is shown for it

#### Scenario: Show row replaces the favorite tile
#### Scenario: Favorite with a show row
- **WHEN** an app is a favorite and also has a show row
- **THEN** it appears both as the row's first tile and in the Favorites row, in its stored position

#### Scenario: Mode switch
- **WHEN** the mode switches and an app's row appears or disappears
- **THEN** the Favorites row is unchanged
