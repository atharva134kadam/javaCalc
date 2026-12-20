FROM php:8.2-apache

# Install PDO MySQL extension
RUN docker-php-ext-install pdo pdo_mysql

# Enable Apache mod_rewrite (optional, good practice)
RUN a2enmod rewrite

# Copy app source to web root
COPY . /var/www/html/

# Make sure index.html is served
WORKDIR /var/www/html

EXPOSE 80
