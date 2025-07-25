#!/bin/bash

# Script to update all HTML files in templates/user directory
# to correctly link to static resources with the "user/" prefix

# Directory containing HTML files
HTML_DIR="src/main/resources/templates/user"

# Loop through all HTML files
for file in "$HTML_DIR"/*.html; do
  echo "Processing $file..."
  
  # Update CSS and JS references
  sed -i 's|href="css/|href="user/css/|g' "$file"
  sed -i 's|src="js/|src="user/js/|g' "$file"
  
  # Update image references
  sed -i 's|src="img/|src="user/img/|g' "$file"
  sed -i 's|href="img/|href="user/img/|g' "$file"
  
  # Update internal links to other HTML pages
  sed -i 's|href="index.html|href="user/index.html|g' "$file"
  sed -i 's|href="pages-|href="user/pages-|g' "$file"
  sed -i 's|href="ui-|href="user/ui-|g' "$file"
  sed -i 's|href="icons-|href="user/icons-|g' "$file"
  sed -i 's|href="charts-|href="user/charts-|g' "$file"
  sed -i 's|href="maps-|href="user/maps-|g' "$file"
  sed -i 's|href="upgrade-|href="user/upgrade-|g' "$file"
  
  echo "Completed processing $file"
done

echo "All HTML files have been updated."