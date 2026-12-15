## MODIFIED Requirements

### Requirement: Favorites beside show rows
A favorite SHALL appear in the Favorites row whenever its app is installed, whether or not the app also has a show row in the current mode, so switching modes never moves or hides a favorite.

#### Scenario: Favorite with a show row
- **WHEN** an app is a favorite and also has a show row
- **THEN** it appears both as the row's first tile and in the Favorites row, in its stored position

#### Scenario: Mode switch
- **WHEN** the mode switches and an app's row appears or disappears
- **THEN** the Favorites row is unchanged
